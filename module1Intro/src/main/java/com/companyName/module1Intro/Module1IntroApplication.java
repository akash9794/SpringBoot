package com.companyName.module1Intro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroApplication implements CommandLineRunner {
	public static void main(String[] args) {

		SpringApplication.run(Module1IntroApplication.class, args);

		//without bean
//		PaymentService paymentService = new PaymentService();
//		paymentService.pay();
	}


	@Autowired
	PaymentService paymentServiceObj1;

	@Autowired
	PaymentService paymentServiceObj2;

	@Override
	public void run(String... args) throws Exception {
		System.out.println(paymentServiceObj1.hashCode());
		paymentServiceObj1.pay();

		System.out.println(paymentServiceObj2.hashCode());
		paymentServiceObj2.pay();
	}
}
