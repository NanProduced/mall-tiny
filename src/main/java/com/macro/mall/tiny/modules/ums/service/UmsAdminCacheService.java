package com.macro.mall.tiny.modules.ums.service;



import com.macro.mall.tiny.modules.ums.model.UmsAdmin;
import com.macro.mall.tiny.modules.ums.model.UmsResource;

import java.util.List;

/**
 * 后台用户缓存管理Service
 * Created by macro on 2020/3/13.
 */
public interface UmsAdminCacheService {
    /**
     * 删除后台用户缓存
     */
    void delAdmin(Long adminId);

    /**
     * 删除后台用户资源列表缓存
     */
    void delResourceList(Long adminId);

    /**
     * 当角色相关资源信息改变时删除相关后台用户缓存
     */
    void delResourceListByRole(Long roleId);

    /**
     * 当角色相关资源信息改变时删除相关后台用户缓存
     */
    void delResourceListByRoleIds(List<Long> roleIds);

    /**
     * 当资源信息改变时，删除资源项目后台用户缓存
     */
    void delResourceListByResource(Long resourceId);

    /**
     * 获取缓存后台用户信息
     */
    UmsAdmin getAdmin(String username);

    /**
     * 设置缓存后台用户信息
     */
    void setAdmin(UmsAdmin admin);

    /**
     * 获取缓存后台用户资源列表
     */
    List<UmsResource> getResourceList(Long adminId);

    /**
     * 设置后台后台用户资源列表
     */
    void setResourceList(Long adminId, List<UmsResource> resourceList);

    /**
     * 获取登录失败次数
     */
    Integer getLoginFailCount(String username);

    /**
     * 设置登录失败次数
     */
    void setLoginFailCount(String username, Integer count);

    /**
     * 增加登录失败次数
     */
    void incrementLoginFailCount(String username);

    /**
     * 清除登录失败次数
     */
    void clearLoginFailCount(String username);

    /**
     * 检查账号是否被锁定
     */
    Boolean isAccountLocked(String username);

    /**
     * 锁定账号
     */
    void lockAccount(String username, long lockTimeSeconds);

    /**
     * 解锁账号
     */
    void unlockAccount(String username);

    /**
     * 获取用户的token
     */
    String getUserToken(String username);

    /**
     * 设置用户的token
     */
    void setUserToken(String username, String token);

    /**
     * 删除用户的token
     */
    void delUserToken(String username);
}
