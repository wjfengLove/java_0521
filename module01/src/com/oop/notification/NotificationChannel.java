package com.oop.notification;

/**
 * @author : wenjianfeng
 * @date : 2026/5/21
 * @description : ToDo
 */
public interface NotificationChannel {
    // 接口中的方法默认是 public abstract 的，所以这里不需要显式声明
    void sendNotification(String userId, String message);
}
