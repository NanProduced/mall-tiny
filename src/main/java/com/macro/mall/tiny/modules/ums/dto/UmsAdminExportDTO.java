package com.macro.mall.tiny.modules.ums.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.macro.mall.tiny.common.annotation.SensitiveField;
import com.macro.mall.tiny.common.enums.SensitiveTypeEnum;
import lombok.Data;

import java.util.Date;

/**
 * 用户导出DTO
 * Created by macro on 2024/01/01.
 */
@Data
public class UmsAdminExportDTO {

    @ExcelProperty("用户ID")
    @ColumnWidth(10)
    private Long id;

    @ExcelProperty("用户名")
    @ColumnWidth(15)
    private String username;

    @ExcelProperty("昵称")
    @ColumnWidth(15)
    private String nickName;

    @ExcelProperty("邮箱")
    @ColumnWidth(25)
    @SensitiveField(SensitiveTypeEnum.EMAIL)
    private String email;

    @ExcelProperty("备注")
    @ColumnWidth(20)
    private String note;

    @ExcelProperty("创建时间")
    @ColumnWidth(20)
    private Date createTime;

    @ExcelProperty("最后登录时间")
    @ColumnWidth(20)
    private Date loginTime;

    @ExcelProperty("状态")
    @ColumnWidth(10)
    private String status;
}
