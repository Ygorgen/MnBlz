package com.mnbeleza;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MnBelezaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MnBelezaApplication.class, args);
	}

}
