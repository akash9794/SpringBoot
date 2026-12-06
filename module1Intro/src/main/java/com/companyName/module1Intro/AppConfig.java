package com.companyName.module1Intro;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {
    @Bean
    @Scope("prototype") // new instance every time
    public PaymentService paymentService() {
        //some logic -> now developer has the full control how the bean will be created
        return new PaymentService();
    }
}
