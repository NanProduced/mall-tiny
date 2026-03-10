package com.macro.mall.tiny.modules.ums.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import lombok.Data;

import java.util.Date;

/**
 * 后台用户Excel导出VO
 * Created by macro on 2024/01/01.
 */
@Data
@HeadRowHeight(20)
@ContentRowHeight(18)
@ColumnWidth(15)
public class UmsAdminExcelVO {

    @ExcelProperty("ID")
    private Long id;

    @ExcelProperty("用户名")
    private String username;

    @ExcelProperty("昵称")
    private String nickName;

    @ExcelProperty("邮箱")
    private String email;

    @ExcelProperty("手机号")
    private String phone;

    @ExcelProperty("状态")
    private String status;

    @ExcelProperty("创建时间")
    @ColumnWidth(20)
    private Date createTime;

    @ExcelProperty("最后登录时间")
    @ColumnWidth(20)
    private Date loginTime;
}
