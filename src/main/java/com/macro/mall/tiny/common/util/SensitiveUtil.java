package com.macro.mall.tiny.common.util;

import com.macro.mall.tiny.common.enums.SensitiveTypeEnum;
import org.springframework.util.StringUtils;

/**
 * 数据脱敏工具类
 * Created by macro on 2024/01/01.
 */
public class SensitiveUtil {

    /**
     * 脱敏处理
     *
     * @param value 原始值
     * @param type  脱敏类型
     * @return 脱敏后的值
     */
    public static String desensitize(String value, SensitiveTypeEnum type) {
        if (!StringUtils.hasText(value)) {
            return value;
        }

        int prefixLen = type.getPrefixNoMaskLen();
        int suffixLen = type.getSuffixNoMaskLen();
        int length = value.length();

        // 密码类型全部隐藏
        if (type == SensitiveTypeEnum.PASSWORD) {
            return "********";
        }

        // 如果字符串长度小于等于前后保留长度之和，则返回原值
        if (length <= prefixLen + suffixLen) {
            return value;
        }

        StringBuilder sb = new StringBuilder();
        sb.append(value, 0, prefixLen);

        int maskLen = length - prefixLen - suffixLen;
        for (int i = 0; i < maskLen; i++) {
            sb.append("*");
        }

        sb.append(value.substring(length - suffixLen));

        return sb.toString();
    }

    /**
     * 手机号脱敏
     */
    public static String mobile(String mobile) {
        return desensitize(mobile, SensitiveTypeEnum.MOBILE);
    }

    /**
     * 邮箱脱敏
     */
    public static String email(String email) {
        if (!StringUtils.hasText(email) || !email.contains("@")) {
            return email;
        }
        String[] parts = email.split("@");
        String localPart = desensitize(parts[0], SensitiveTypeEnum.EMAIL);
        return localPart + "@" + parts[1];
    }

    /**
     * 身份证号脱敏
     */
    public static String idCard(String idCard) {
        return desensitize(idCard, SensitiveTypeEnum.ID_CARD);
    }

    /**
     * 姓名脱敏
     */
    public static String name(String name) {
        return desensitize(name, SensitiveTypeEnum.NAME);
    }

    /**
     * 银行卡号脱敏
     */
    public static String bankCard(String bankCard) {
        return desensitize(bankCard, SensitiveTypeEnum.BANK_CARD);
    }
}
