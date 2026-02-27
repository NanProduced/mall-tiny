package com.macro.mall.tiny.modules.ums.service;

/**
 * 登录失败记录Service
 * Created by macro on 2024/01/01.
 */
public interface UmsAdminLoginFailService {

    /**
     * 记录登录失败
     *
     * @param username 用户名
     * @return 当前失败次数
     */
    int recordLoginFail(String username);

    /**
     * 获取登录失败次数
     *
     * @param username 用户名
     * @return 失败次数
     */
    int getLoginFailCount(String username);

    /**
     * 检查账号是否被锁定
     *
     * @param username 用户名
     * @return true-已锁定，false-未锁定
     */
    boolean isLocked(String username);

    /**
     * 获取锁定剩余时间（秒）
     *
     * @param username 用户名
     * @return 剩余秒数，未锁定返回0
     */
    long getLockTimeRemaining(String username);

    /**
     * 清除登录失败记录（登录成功时调用）
     *
     * @param username 用户名
     */
    void clearLoginFail(String username);

    /**
     * 锁定账号
     *
     * @param username 用户名
     */
    void lockAccount(String username);
}
