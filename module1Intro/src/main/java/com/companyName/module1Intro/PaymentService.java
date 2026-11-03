package com.companyName.module1Intro;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

//@Component
public class PaymentService {
    void pay() {
        System.out.println("Paying...");
    }

    @PostConstruct
    void postConstruct() {
        System.out.println("Before Paying...");
    }

    @PreDestroy
    void preDestroy() {
        System.out.println("After Paying...");
    }
}
