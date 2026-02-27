package com.macro.mall.tiny.modules.ums.service.impl;

import com.macro.mall.tiny.common.service.RedisService;
import com.macro.mall.tiny.modules.ums.service.UmsAdminLoginFailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * 登录失败记录Service实现类
 * Created by macro on 2024/01/01.
 */
@Service
public class UmsAdminLoginFailServiceImpl implements UmsAdminLoginFailService {

    @Autowired
    private RedisService redisService;

    @Value("${redis.database}")
    private String REDIS_DATABASE;

    /**
     * 登录失败计数key前缀
     */
    private static final String LOGIN_FAIL_COUNT_KEY = "ums:loginFailCount";

    /**
     * 账号锁定key前缀
     */
    private static final String LOGIN_LOCK_KEY = "ums:loginLock";

    /**
     * 最大失败次数
     */
    private static final int MAX_FAIL_COUNT = 5;

    /**
     * 失败计数时间窗口（10分钟）
     */
    private static final long FAIL_COUNT_WINDOW = 10 * 60;

    /**
     * 锁定时间（30分钟）
     */
    private static final long LOCK_TIME = 30 * 60;

    @Override
    public int recordLoginFail(String username) {
        String failCountKey = REDIS_DATABASE + ":" + LOGIN_FAIL_COUNT_KEY + ":" + username;

        // 增加失败次数
        Long count = redisService.incr(failCountKey, 1);

        // 设置过期时间（首次失败时设置）
        if (count != null && count == 1) {
            redisService.expire(failCountKey, FAIL_COUNT_WINDOW);
        }

        // 达到最大失败次数，锁定账号
        if (count != null && count >= MAX_FAIL_COUNT) {
            lockAccount(username);
            // 删除失败计数
            redisService.del(failCountKey);
        }

        return count != null ? count.intValue() : 0;
    }

    @Override
    public int getLoginFailCount(String username) {
        String failCountKey = REDIS_DATABASE + ":" + LOGIN_FAIL_COUNT_KEY + ":" + username;
        Object count = redisService.get(failCountKey);
        return count != null ? Integer.parseInt(count.toString()) : 0;
    }

    @Override
    public boolean isLocked(String username) {
        String lockKey = REDIS_DATABASE + ":" + LOGIN_LOCK_KEY + ":" + username;
        return redisService.hasKey(lockKey);
    }

    @Override
    public long getLockTimeRemaining(String username) {
        String lockKey = REDIS_DATABASE + ":" + LOGIN_LOCK_KEY + ":" + username;
        Long expire = redisService.getExpire(lockKey);
        return expire != null && expire > 0 ? expire : 0;
    }

    @Override
    public void clearLoginFail(String username) {
        String failCountKey = REDIS_DATABASE + ":" + LOGIN_FAIL_COUNT_KEY + ":" + username;
        redisService.del(failCountKey);
    }

    @Override
    public void lockAccount(String username) {
        String lockKey = REDIS_DATABASE + ":" + LOGIN_LOCK_KEY + ":" + username;
        redisService.set(lockKey, "1", LOCK_TIME);
    }
}
