package com.example.btvn_ss1_javaweb;

import com.example.btvn_ss1_javaweb.config.AppConfig;
import com.example.btvn_ss1_javaweb.model.SystemConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        SystemConfig systemConfig = context.getBean(SystemConfig.class);

        systemConfig.display();
    }


}
