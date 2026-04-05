package com.example.btvn6_ss1_javaweb;

import org.springframework.stereotype.Component;

@Component
public class SoundNotification implements NotificationService{
    @Override
    public void notify(String username) {
        System.out.println("Thông báo cho khu vực thường!");
    }
}
