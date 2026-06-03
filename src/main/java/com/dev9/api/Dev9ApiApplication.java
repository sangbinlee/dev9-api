package com.dev9.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

//@EnableJpaRepositories(basePackages = "com.dev9.api")
//@EntityScan(basePackages = "com.dev9.api")
@SpringBootApplication
public class Dev9ApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(Dev9ApiApplication.class, args);
	}

}
