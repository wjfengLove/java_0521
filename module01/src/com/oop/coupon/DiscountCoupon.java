package com.oop.coupon;

import java.math.BigDecimal;

/**
 * @author : wenjianfeng
 * @date : 2026/5/21
 * @description : ToDo
 */
public class DiscountCoupon extends BaseCoupon {
    private BigDecimal rate;
    public DiscountCoupon(String couponId, BigDecimal minSpend, BigDecimal rate) {
        super(couponId, minSpend);
        this.rate = rate;
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal orderAmount) {
        System.out.println("【折扣计算】触发打 " + rate.multiply(new BigDecimal("10")) + " 折");
        return orderAmount.multiply(rate);
    }
}
