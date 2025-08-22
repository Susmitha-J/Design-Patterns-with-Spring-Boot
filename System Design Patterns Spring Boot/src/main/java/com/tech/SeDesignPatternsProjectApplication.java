package com.tech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class })
public class SeDesignPatternsProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SeDesignPatternsProjectApplication.class, args);
	}

}
