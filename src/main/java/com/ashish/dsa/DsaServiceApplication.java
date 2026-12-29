package com.ashish.dsa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class DsaServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsaServiceApplication.class, args);
	}

}


//DSA-Sheet-Microservices
//│
//		├── user-service/
//		├── dsa-service/
//		├── progress-service/
//		├── review-service/
//		├── leaderboard-service/
//		├── admin-service/
//		├── eureka-server/
//		└── api-gateway/