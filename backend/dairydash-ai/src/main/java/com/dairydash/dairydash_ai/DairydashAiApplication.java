package com.dairydash.dairydash_ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication // (scanBasePackages = "com.dairydash")
//@EnableJpaRepositories(basePackages = "com.dairydash")
//@EntityScan("com.dairydash")
public class DairydashAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DairydashAiApplication.class, args);
	}

}
