package service.impl;

import service.NotificationService;

public class EmailNotification implements NotificationService {
    @Override
    public void sendNotification(String message, String recipient) {
        System.out.println("[EMAIL] На адрес " + recipient + " отправлено письмо: " + message);
    }
}