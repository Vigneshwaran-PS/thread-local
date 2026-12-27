package com.threadlocal.learning;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ThreadlocalApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ThreadlocalApplication.class, args);
	}


	// Pure java thread local - explains how it is working in spring boot
	@Override
	public void run(String... args) throws Exception {

		Test.threadLocal.set("---> Am parent");

		System.out.println("Parent value: " + Test.threadLocal.get());

		Runnable runnable = decorate(() -> {
			System.out.println("Child Task: " + Thread.currentThread().getName());
			System.out.println("Child value: " + Test.threadLocal.get());
		});

		Thread thread = new Thread(runnable);
		thread.start();
		thread.join();

		Test.threadLocal.remove();
	}

	private static Runnable decorate(Runnable runnable) {

		String parentValue = Test.threadLocal.get();

		System.out.println("Decorate 1: " + Thread.currentThread().getName());

		return () -> {
			try {
				System.out.println("Decorate 2: " + Thread.currentThread().getName());

				Test.threadLocal.set(parentValue);
				runnable.run();

			} finally {
				Test.threadLocal.remove();
			}
		};
	}

	static class Test {
		static final ThreadLocal<String> threadLocal = new ThreadLocal<>();
	}
}
