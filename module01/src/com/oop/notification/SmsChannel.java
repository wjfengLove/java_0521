package com.oop.notification;

/**
 * @author : wenjianfeng
 * @date : 2026/5/21
 * @description : ToDo
 */
public class SmsChannel implements NotificationChannel {
    @Override
    public void sendNotification(String userId, String message) {
        // 模拟第三方短信运营商发送短信通知的逻辑
        System.out.println("[短信渠道] 正在向用户(" + userId + ") 发送底层短信: " + message);
    }
}
