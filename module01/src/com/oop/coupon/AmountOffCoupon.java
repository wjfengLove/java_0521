package com.oop.coupon;

import java.math.BigDecimal;

/**
 * @author : wenjianfeng
 * @date : 2026/5/21
 * @description : ToDo
 */
public class AmountOffCoupon extends  BaseCoupon{
    private BigDecimal discountAmount;

    public AmountOffCoupon(String couponId, BigDecimal minSpend, BigDecimal discountAmount) {
        super(couponId, minSpend);
        this.discountAmount = discountAmount;
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal orderAmount) {
        System.out.println("【满减计算】触发满 " + super.isEligible(orderAmount) + " 减 " + discountAmount);
        return orderAmount.subtract(discountAmount);
    }
}
