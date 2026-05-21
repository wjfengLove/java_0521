package com.oop.service;

/**
 * @author : wenjianfeng
 * @date : 2026/5/21
 * @description : ToDo
 */

import com.oop.coupon.BaseCoupon;
import com.oop.notification.NotificationChannel;

import java.math.BigDecimal;

/**
 * 订单处理器：完美的“开闭原则”践行者
 */
public class OrderProcessor {
    // 依赖倒置原则：只依赖抽象和接口，不依赖具体实现
    private final BaseCoupon coupon;
    private final NotificationChannel notificationChannel;

    public OrderProcessor(BaseCoupon coupon, NotificationChannel notificationChannel) {
        this.coupon = coupon;
        this.notificationChannel = notificationChannel;
    }

    public void process(String userId, BigDecimal originAmount) {
        System.out.println("---开始处理用户【" + userId + "】的订单---");
        System.out.println("订单原价: $" + originAmount);

        BigDecimal finalAmount = originAmount;
        if(coupon.isEligible(originAmount)) {
            finalAmount = coupon.calculateDiscount(originAmount);
        } else {
            System.out.println("订单不满足优惠券使用条件，无法享受优惠");
        }

        System.out.println("订单最终价: $" + finalAmount);
        String msg = "您的订单已成功扣款 $" + finalAmount + "，感谢您的购买！";
        notificationChannel.sendNotification(userId, msg);

        System.out.println("---订单处理完成---\n");
    }
}
