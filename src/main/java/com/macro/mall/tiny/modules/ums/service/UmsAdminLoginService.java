package com.macro.mall.tiny.modules.ums.service;

public interface UmsAdminLoginService {

    void recordLoginFailed(String username);

    boolean isAccountLocked(String username);

    void clearLoginFailed(String username);

    void invalidateOldToken(String username, String newToken);

    boolean isValidToken(String username, String token);

    void invalidateToken(String username);
}
