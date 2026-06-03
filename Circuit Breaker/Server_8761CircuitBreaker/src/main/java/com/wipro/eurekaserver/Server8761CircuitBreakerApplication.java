package com.wipro.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer

public class Server8761CircuitBreakerApplication {

	public static void main(String[] args) {
		SpringApplication.run(Server8761CircuitBreakerApplication.class, args);
	}

}
