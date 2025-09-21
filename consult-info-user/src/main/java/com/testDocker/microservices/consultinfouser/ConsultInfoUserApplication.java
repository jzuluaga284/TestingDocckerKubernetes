package com.testDocker.microservices.consultinfouser;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ConsultInfoUserApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConsultInfoUserApplication.class, args);
	}

}
