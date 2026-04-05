package com.example.btvn6_ss1_javaweb;

import com.example.btvn6_ss1_javaweb.config.AppConfig;
import com.example.btvn6_ss1_javaweb.service.PlaySessionService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        PlaySessionService service = context.getBean(PlaySessionService.class);

        System.out.println("--- Test Case 1: Canh bao het gio ---");
        service.checkBalance("Gamer_VIP_01", 4500);

        System.out.println("\n--- Test Case 2: So du an toan ---");
        service.checkBalance("Gamer_Normal_02", 15000);

        System.out.println("\n--- Test Case 3:Ten trong ---");
        service.checkBalance(null, 2000);

        System.out.println("\n--- Test Case 4:So du am ---");
        service.checkBalance("Gamer_Error_03", -100);

        context.close();


    }
}
