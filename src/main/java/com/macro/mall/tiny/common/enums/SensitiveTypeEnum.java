package com.macro.mall.tiny.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 数据脱敏类型枚举
 * Created by macro on 2024/01/01.
 */
@Getter
@AllArgsConstructor
public enum SensitiveTypeEnum {

    /**
     * 默认脱敏（显示前1后1）
     */
    DEFAULT("默认", 1, 1),

    /**
     * 手机号脱敏（显示前3后4）
     */
    MOBILE("手机号", 3, 4),

    /**
     * 邮箱脱敏（显示前2后4）
     */
    EMAIL("邮箱", 2, 4),

    /**
     * 身份证号脱敏（显示前3后4）
     */
    ID_CARD("身份证号", 3, 4),

    /**
     * 银行卡号脱敏（显示前4后4）
     */
    BANK_CARD("银行卡号", 4, 4),

    /**
     * 姓名脱敏（显示前1后0）
     */
    NAME("姓名", 1, 0),

    /**
     * 地址脱敏（显示前6后0）
     */
    ADDRESS("地址", 6, 0),

    /**
     * 密码脱敏（全部隐藏）
     */
    PASSWORD("密码", 0, 0);

    private final String desc;
    private final int prefixNoMaskLen;
    private final int suffixNoMaskLen;
}
