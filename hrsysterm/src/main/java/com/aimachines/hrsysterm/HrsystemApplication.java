package com.aimachines.hrsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.aimachines.hrsystem")
public class HrsystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(HrsystemApplication.class, args);
	}
}
