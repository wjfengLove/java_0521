package com.oop.coupon;

import com.oop.notification.NotificationChannel;
import com.oop.notification.SmsChannel;
import com.oop.notification.WeChatChannel;
import com.oop.service.OrderProcessor;

import java.math.BigDecimal;

/**
 * @author : wenjianfeng
 * @date : 2026/5/21
 * @description : ToDo
 */
public class MainApp {
    public static void main(String[] args) {
        // 准备测试数据
        BigDecimal orderAmount = new BigDecimal("250.00");
        String userId = "USR_9527";


        // ================================================
        // 场景A:用户持有满减券，选择短信通知
        // ================================================
        BaseCoupon couponA = new AmountOffCoupon("COUPON_001", new BigDecimal("200.00"), new BigDecimal("50.00"));
        NotificationChannel channelA = new SmsChannel();

        OrderProcessor processorA = new OrderProcessor(couponA, channelA);
        processorA.process(userId, orderAmount);

        // ================================================
        // 场景B:运行策略变更，改用折扣券，选择微信通知
        // ================================================
        BaseCoupon couponB = new DiscountCoupon("COUPON_002", new BigDecimal("150.00"), new BigDecimal("0.20"));
        NotificationChannel channelB = new WeChatChannel();

        OrderProcessor processorB = new OrderProcessor(couponB, channelB);
        processorB.process(userId, orderAmount);

    }
}
