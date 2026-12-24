package com.jjbmanager.jjbBack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.Clock;

@SpringBootApplication
public class JjbBackApplication {

	public static void main(String[] args) {
		SpringApplication.run(JjbBackApplication.class, args);
	}

	@Bean
	public Clock clock() {
		return Clock.systemDefaultZone();
		
	}

}
