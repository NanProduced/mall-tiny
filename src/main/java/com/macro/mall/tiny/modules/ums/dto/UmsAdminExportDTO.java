package com.macro.mall.tiny.modules.ums.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.util.Date;

/**
 * 用户导出DTO
 */
@Data
@ColumnWidth(20)
public class UmsAdminExportDTO {

    @ExcelProperty("ID")
    private Long id;

    @ExcelProperty("用户名")
    private String username;

    @ExcelProperty("昵称")
    private String nickName;

    @ExcelProperty("邮箱")
    private String email;

    @ExcelProperty("创建时间")
    private Date createTime;

    @ExcelProperty("最后登录时间")
    private Date loginTime;

    @ExcelProperty("状态")
    private String status;

    /**
     * 邮箱脱敏
     */
    private String desensitizeEmail(String email) {
        if (email == null || email.length() == 0) {
            return "";
        }
        int index = email.indexOf("@");
        if (index <= 1) {
            return email;
        }
        return email.substring(0, 1) + "****" + email.substring(index);
    }

    public void setEmail(String email) {
        this.email = desensitizeEmail(email);
    }

    public void setStatus(Integer status) {
        this.status = status != null && status.equals(1) ? "启用" : "禁用";
    }
}
