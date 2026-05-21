package com.oop.notification;

/**
 * @author : wenjianfeng
 * @date : 2026/5/21
 * @description : ToDo
 */
public class WeChatChannel implements NotificationChannel {
    @Override
    public void sendNotification(String userId, String message) {
        // 模拟第三方微信运营商发送微信通知的逻辑
        System.out.println("[微信渠道] 正在推送公众号模板消息给(" + userId + "): " + message);
    }
}
