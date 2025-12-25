package com.smarttasker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SmartTaskerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartTaskerApplication.class, args);
	}

}
