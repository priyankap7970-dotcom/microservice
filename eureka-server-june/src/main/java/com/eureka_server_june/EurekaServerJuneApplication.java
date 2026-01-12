package com.eureka_server_june;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerJuneApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerJuneApplication.class, args);
	}

}
