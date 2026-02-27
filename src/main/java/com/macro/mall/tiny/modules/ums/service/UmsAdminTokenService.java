package com.macro.mall.tiny.modules.ums.service;

/**
 * 用户Token管理Service（互斥登录）
 * Created by macro on 2024/01/01.
 */
public interface UmsAdminTokenService {

    /**
     * 绑定用户与token（互斥登录）
     * 同一用户只能有一个有效token
     *
     * @param username 用户名
     * @param token    JWT token
     */
    void bindToken(String username, String token);

    /**
     * 验证token是否有效
     *
     * @param username 用户名
     * @param token    JWT token
     * @return true-有效，false-无效（被挤下线）
     */
    boolean validateToken(String username, String token);

    /**
     * 获取用户当前有效token
     *
     * @param username 用户名
     * @return 有效token，不存在返回null
     */
    String getValidToken(String username);

    /**
     * 移除用户token（登出时调用）
     *
     * @param username 用户名
     */
    void removeToken(String username);

    /**
     * 强制下线其他设备（可选）
     *
     * @param username 用户名
     */
    void forceLogout(String username);
}
