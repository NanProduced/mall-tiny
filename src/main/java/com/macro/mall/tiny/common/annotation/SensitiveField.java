package com.macro.mall.tiny.common.annotation;

import com.macro.mall.tiny.common.enums.SensitiveTypeEnum;

import java.lang.annotation.*;

/**
 * 数据脱敏注解
 * Created by macro on 2024/01/01.
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SensitiveField {
    /**
     * 脱敏类型
     */
    SensitiveTypeEnum value() default SensitiveTypeEnum.DEFAULT;
}
