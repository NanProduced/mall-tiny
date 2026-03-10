package com.macro.mall.tiny.modules.ums.service;

import com.macro.mall.tiny.MallTinyApplicationTests;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * UmsAdminService测试类
 * Created by macro on 2024/01/01.
 */
@SpringBootTest
public class UmsAdminServiceTest extends MallTinyApplicationTests {

    @Autowired
    private UmsAdminService adminService;

    @Test
    public void testExport() {
        // 测试导出功能
        byte[] excelBytes = adminService.export(null);
        System.out.println("Excel文件大小: " + excelBytes.length + " bytes");
        assert excelBytes.length > 0;
    }

    @Test
    public void testLoginFailCount() {
        // 测试登录失败次数增加
        String username = "testUser";
        adminService.incrementLoginFailCount(username);
        adminService.resetLoginFailCount(username);
        System.out.println("登录失败次数测试完成");
    }

    @Test
    public void testAccountLock() {
        // 测试账号锁定
        String username = "testUser2";
        for (int i = 0; i < 5; i++) {
            adminService.incrementLoginFailCount(username);
        }
        boolean isLocked = adminService.isAccountLocked(username);
        System.out.println("账号是否锁定: " + isLocked);
    }
}
