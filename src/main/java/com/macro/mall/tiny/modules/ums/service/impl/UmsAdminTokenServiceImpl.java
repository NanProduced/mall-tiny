package com.macro.mall.tiny.modules.ums.service.impl;

import com.macro.mall.tiny.common.service.RedisService;
import com.macro.mall.tiny.modules.ums.service.UmsAdminTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * 用户Token管理Service实现类（互斥登录）
 * Created by macro on 2024/01/01.
 */
@Service
public class UmsAdminTokenServiceImpl implements UmsAdminTokenService {

    @Autowired
    private RedisService redisService;

    @Value("${redis.database}")
    private String REDIS_DATABASE;

    @Value("${jwt.expiration:604800}")
    private Long TOKEN_EXPIRE;

    /**
     * 用户token绑定key前缀
     */
    private static final String USER_TOKEN_KEY = "ums:userToken";

    @Override
    public void bindToken(String username, String token) {
        String key = REDIS_DATABASE + ":" + USER_TOKEN_KEY + ":" + username;
        // 存储token，过期时间与JWT一致
        redisService.set(key, token, TOKEN_EXPIRE);
    }

    @Override
    public boolean validateToken(String username, String token) {
        String key = REDIS_DATABASE + ":" + USER_TOKEN_KEY + ":" + username;
        Object storedToken = redisService.get(key);

        // 如果没有存储的token，说明已过期或不存在
        if (storedToken == null) {
            return false;
        }

        // 比较token是否一致（互斥登录：只有最新的token有效）
        return storedToken.toString().equals(token);
    }

    @Override
    public String getValidToken(String username) {
        String key = REDIS_DATABASE + ":" + USER_TOKEN_KEY + ":" + username;
        Object token = redisService.get(key);
        return token != null ? token.toString() : null;
    }

    @Override
    public void removeToken(String username) {
        String key = REDIS_DATABASE + ":" + USER_TOKEN_KEY + ":" + username;
        redisService.del(key);
    }

    @Override
    public void forceLogout(String username) {
        // 强制下线即删除token绑定，下次请求时会被拦截
        removeToken(username);
    }
}
