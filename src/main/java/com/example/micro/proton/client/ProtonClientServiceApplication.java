package com.example.micro.proton.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@EnableDiscoveryClient
@SpringBootApplication
public class ProtonClientServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProtonClientServiceApplication.class, args);
	}

}
