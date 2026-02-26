package com.example.demo.enums;

import com.example.demo.enums.config.ExposedOptions;

/**
 * 支払い方法を表すEnum。
 * <p>
 *     このEnumは、支払い方法を管理するために使用されます。
 *     例えば、クレジットカードでの支払いを表すCREDIT、現金での支払いを表すCASHなどがあります。
 * </p>
 */
@ExposedOptions
public enum PaymentMethod {
    CREDIT,
    CASH
}