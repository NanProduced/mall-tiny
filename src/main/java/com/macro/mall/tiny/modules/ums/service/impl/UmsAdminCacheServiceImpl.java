package com.macro.mall.tiny.modules.ums.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.macro.mall.tiny.common.service.RedisService;
import com.macro.mall.tiny.modules.ums.mapper.UmsAdminMapper;
import com.macro.mall.tiny.modules.ums.model.UmsAdmin;
import com.macro.mall.tiny.modules.ums.model.UmsAdminRoleRelation;
import com.macro.mall.tiny.modules.ums.model.UmsResource;
import com.macro.mall.tiny.modules.ums.service.UmsAdminCacheService;
import com.macro.mall.tiny.modules.ums.service.UmsAdminRoleRelationService;
import com.macro.mall.tiny.modules.ums.service.UmsAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 后台用户缓存管理Service实现类
 * Created by macro on 2020/3/13.
 */
@Service
public class UmsAdminCacheServiceImpl implements UmsAdminCacheService {
    @Autowired
    private UmsAdminService adminService;
    @Autowired
    private RedisService redisService;
    @Autowired
    private UmsAdminMapper adminMapper;
    @Autowired
    private UmsAdminRoleRelationService adminRoleRelationService;
    @Value("${redis.database}")
    private String REDIS_DATABASE;
    @Value("${redis.expire.common}")
    private Long REDIS_EXPIRE;
    @Value("${redis.key.admin}")
    private String REDIS_KEY_ADMIN;
    @Value("${redis.key.resourceList}")
    private String REDIS_KEY_RESOURCE_LIST;
    @Value("${redis.key.loginFailCount}")
    private String REDIS_KEY_LOGIN_FAIL_COUNT;
    @Value("${redis.key.accountLock}")
    private String REDIS_KEY_ACCOUNT_LOCK;
    @Value("${redis.key.userToken}")
    private String REDIS_KEY_USER_TOKEN;
    @Value("${redis.expire.loginFailCount}")
    private Long REDIS_EXPIRE_LOGIN_FAIL_COUNT;
    @Value("${redis.expire.accountLock}")
    private Long REDIS_EXPIRE_ACCOUNT_LOCK;

    @Override
    public void delAdmin(Long adminId) {
        UmsAdmin admin = adminService.getById(adminId);
        if (admin != null) {
            String key = REDIS_DATABASE + ":" + REDIS_KEY_ADMIN + ":" + admin.getUsername();
            redisService.del(key);
        }
    }

    @Override
    public void delResourceList(Long adminId) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_RESOURCE_LIST + ":" + adminId;
        redisService.del(key);
    }

    @Override
    public void delResourceListByRole(Long roleId) {
        QueryWrapper<UmsAdminRoleRelation> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(UmsAdminRoleRelation::getRoleId,roleId);
        List<UmsAdminRoleRelation> relationList = adminRoleRelationService.list(wrapper);
        if (CollUtil.isNotEmpty(relationList)) {
            String keyPrefix = REDIS_DATABASE + ":" + REDIS_KEY_RESOURCE_LIST + ":";
            List<String> keys = relationList.stream().map(relation -> keyPrefix + relation.getAdminId()).collect(Collectors.toList());
            redisService.del(keys);
        }
    }

    @Override
    public void delResourceListByRoleIds(List<Long> roleIds) {
        QueryWrapper<UmsAdminRoleRelation> wrapper = new QueryWrapper<>();
        wrapper.lambda().in(UmsAdminRoleRelation::getRoleId,roleIds);
        List<UmsAdminRoleRelation> relationList = adminRoleRelationService.list(wrapper);
        if (CollUtil.isNotEmpty(relationList)) {
            String keyPrefix = REDIS_DATABASE + ":" + REDIS_KEY_RESOURCE_LIST + ":";
            List<String> keys = relationList.stream().map(relation -> keyPrefix + relation.getAdminId()).collect(Collectors.toList());
            redisService.del(keys);
        }
    }

    @Override
    public void delResourceListByResource(Long resourceId) {
        List<Long> adminIdList = adminMapper.getAdminIdList(resourceId);
        if (CollUtil.isNotEmpty(adminIdList)) {
            String keyPrefix = REDIS_DATABASE + ":" + REDIS_KEY_RESOURCE_LIST + ":";
            List<String> keys = adminIdList.stream().map(adminId -> keyPrefix + adminId).collect(Collectors.toList());
            redisService.del(keys);
        }
    }

    @Override
    public UmsAdmin getAdmin(String username) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_ADMIN + ":" + username;
        return (UmsAdmin) redisService.get(key);
    }

    @Override
    public void setAdmin(UmsAdmin admin) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_ADMIN + ":" + admin.getUsername();
        redisService.set(key, admin, REDIS_EXPIRE);
    }

    @Override
    public List<UmsResource> getResourceList(Long adminId) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_RESOURCE_LIST + ":" + adminId;
        return (List<UmsResource>) redisService.get(key);
    }

    @Override
    public void setResourceList(Long adminId, List<UmsResource> resourceList) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_RESOURCE_LIST + ":" + adminId;
        redisService.set(key, resourceList, REDIS_EXPIRE);
    }

    @Override
    public Integer getLoginFailCount(String username) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_LOGIN_FAIL_COUNT + ":" + username;
        Object count = redisService.get(key);
        return count == null ? 0 : (Integer) count;
    }

    @Override
    public void setLoginFailCount(String username, Integer count) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_LOGIN_FAIL_COUNT + ":" + username;
        redisService.set(key, count, REDIS_EXPIRE_LOGIN_FAIL_COUNT);
    }

    @Override
    public void incrementLoginFailCount(String username) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_LOGIN_FAIL_COUNT + ":" + username;
        redisService.incr(key, 1);
        redisService.expire(key, REDIS_EXPIRE_LOGIN_FAIL_COUNT);
    }

    @Override
    public void clearLoginFailCount(String username) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_LOGIN_FAIL_COUNT + ":" + username;
        redisService.del(key);
    }

    @Override
    public Boolean isAccountLocked(String username) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_ACCOUNT_LOCK + ":" + username;
        return redisService.hasKey(key);
    }

    @Override
    public void lockAccount(String username, long lockTimeSeconds) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_ACCOUNT_LOCK + ":" + username;
        redisService.set(key, "locked", lockTimeSeconds);
    }

    @Override
    public void unlockAccount(String username) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_ACCOUNT_LOCK + ":" + username;
        redisService.del(key);
    }

    @Override
    public String getUserToken(String username) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_USER_TOKEN + ":" + username;
        return (String) redisService.get(key);
    }

    @Override
    public void setUserToken(String username, String token) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_USER_TOKEN + ":" + username;
        redisService.set(key, token, REDIS_EXPIRE);
    }

    @Override
    public void delUserToken(String username) {
        String key = REDIS_DATABASE + ":" + REDIS_KEY_USER_TOKEN + ":" + username;
        redisService.del(key);
    }
}
