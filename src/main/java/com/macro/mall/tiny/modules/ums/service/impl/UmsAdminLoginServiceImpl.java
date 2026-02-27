package com.macro.mall.tiny.modules.ums.service.impl;

import com.macro.mall.tiny.common.service.RedisService;
import com.macro.mall.tiny.modules.ums.service.UmsAdminLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class UmsAdminLoginServiceImpl implements UmsAdminLoginService {

    @Autowired
    private RedisService redisService;

    @Value("${redis.database}")
    private String redisDatabase;

    private static final String LOGIN_FAILED_COUNT_KEY = "ums:login:failed:count:";
    private static final String LOGIN_LOCKED_KEY = "ums:login:locked:";
    private static final String VALID_TOKEN_KEY = "ums:login:token:";

    private static final int MAX_FAILED_COUNT = 5;
    private static final long FAILED_EXPIRE_SECONDS = 10 * 60;
    private static final long LOCKED_EXPIRE_SECONDS = 30 * 60;

    @Override
    public void recordLoginFailed(String username) {
        String countKey = redisDatabase + ":" + LOGIN_FAILED_COUNT_KEY + username;
        Long count = redisService.incr(countKey, 1);
        if (count == 1) {
            redisService.expire(countKey, FAILED_EXPIRE_SECONDS);
        }
        if (count >= MAX_FAILED_COUNT) {
            String lockedKey = redisDatabase + ":" + LOGIN_LOCKED_KEY + username;
            redisService.set(lockedKey, "1", LOCKED_EXPIRE_SECONDS);
            redisService.del(countKey);
        }
    }

    @Override
    public boolean isAccountLocked(String username) {
        String lockedKey = redisDatabase + ":" + LOGIN_LOCKED_KEY + username;
        return redisService.hasKey(lockedKey);
    }

    @Override
    public void clearLoginFailed(String username) {
        String countKey = redisDatabase + ":" + LOGIN_FAILED_COUNT_KEY + username;
        redisService.del(countKey);
    }

    @Override
    public void invalidateOldToken(String username, String newToken) {
        String tokenKey = redisDatabase + ":" + VALID_TOKEN_KEY + username;
        redisService.set(tokenKey, newToken, 604800);
    }

    @Override
    public boolean isValidToken(String username, String token) {
        String tokenKey = redisDatabase + ":" + VALID_TOKEN_KEY + username;
        Object storedToken = redisService.get(tokenKey);
        if (storedToken == null) {
            return true;
        }
        return storedToken.equals(token);
    }

    @Override
    public void invalidateToken(String username) {
        String tokenKey = redisDatabase + ":" + VALID_TOKEN_KEY + username;
        redisService.del(tokenKey);
    }
}
