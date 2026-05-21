package com.oop.coupon;

import java.math.BigDecimal;

/**
 * @author : wenjianfeng
 * @date : 2026/5/21
 * @description : ToDo
 */
public abstract class BaseCoupon {
    private String couponId;
    private BigDecimal minSpend;

    public BaseCoupon(String couponId, BigDecimal minSpend) {
        this.couponId = couponId;
        this.minSpend = minSpend;
    }

    // 共性方法
    public boolean isEligible(BigDecimal orderAmount) {
        return orderAmount.compareTo(minSpend) >= 0;
    }

    // 核心抽象方法： 具体怎么扣减金额，子类各自实现（多态的源泉）
    public abstract BigDecimal calculateDiscount(BigDecimal orderAmount);

    // Getter
    public String getCouponId() {
        return couponId;
    }
}
