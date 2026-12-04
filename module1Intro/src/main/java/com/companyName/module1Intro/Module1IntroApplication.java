package com.companyName.module1Intro;

import com.companyName.module1Intro.impl.EmailNotificationService;
import com.companyName.module1Intro.impl.SmsNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroApplication implements CommandLineRunner {
	public static void main(String[] args) {
		SpringApplication.run(Module1IntroApplication.class, args);
	}

//	@Autowired // cannot define as final
//	NotificationService notificationService; //dependency injection


	//Constructor DI (Dependency Injection) --> Preferred --> can also be final
	//for Qualifier
//	final NotificationService notificationService;
//	public Module1IntroApplication(
//			@Qualifier("emailNotif") NotificationService notificationService) {
//		this.notificationService = notificationService;
//	}

	final NotificationService notificationService;
	public Module1IntroApplication(
			NotificationService notificationService) {
			this.notificationService = notificationService;
	}

	@Override
	public void run(String... args) throws Exception {
		notificationService.send("Welcome to Spring Boot!");
	}
}
