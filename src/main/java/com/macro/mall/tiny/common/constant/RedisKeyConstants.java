package com.macro.mall.tiny.common.constant;

/**
 * Redis Key常量类
 */
public interface RedisKeyConstants {

    /**
     * 后台用户信息缓存key
     */
    String REDIS_KEY_ADMIN = "ums:admin";

    /**
     * 后台用户资源列表缓存key
     */
    String REDIS_KEY_RESOURCE_LIST = "ums:resourceList";

    /**
     * 登录失败次数缓存key前缀
     */
    String REDIS_KEY_LOGIN_FAIL_COUNT = "ums:login:fail:count:";

    /**
     * 账号锁定缓存key前缀
     */
    String REDIS_KEY_ACCOUNT_LOCK = "ums:account:lock:";

    /**
     * 用户有效token缓存key前缀
     */
    String REDIS_KEY_USER_TOKEN = "ums:user:token:";
}
