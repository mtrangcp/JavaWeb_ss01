package com.example.btvn_ss1_javaweb.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    @Value("HMT")
    String branchName;

    @Value("9")
    int openingHour;

    public void display(){
        System.out.println("branchName:"+branchName+", openingHour:"+openingHour);
    }


}
