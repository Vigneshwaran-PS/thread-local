package com.threadlocal.learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ThreadlocalApplication {

	public static void main(String[] args) {
		SpringApplication.run(ThreadlocalApplication.class, args);
	}

}
