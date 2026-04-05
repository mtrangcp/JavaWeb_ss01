package com.example.btvn6_ss1_javaweb.service;

import com.example.btvn6_ss1_javaweb.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class PlaySessionService {
    private final NotificationService notificationService;

    public PlaySessionService(@Qualifier("popupNotification") NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void checkBalance(String username, double balance) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Loi: Ten nguoi dung khong duoc de trong.");
            return;
        }

        if (balance < 0) {
            System.out.println("Loi: So du tai khoan khong hop le (am).");
            return;
        }

        if (balance < 5000) {
            notificationService.notify(username);
        } else {
            System.out.println("Tai khoan " + username + " dang hoat dong binh thuong.");
        }
    }
}
