package com.hirehub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class HirehubApplication {

	public static void main(String[] args) {
		SpringApplication.run(HirehubApplication.class, args);
	}

}
