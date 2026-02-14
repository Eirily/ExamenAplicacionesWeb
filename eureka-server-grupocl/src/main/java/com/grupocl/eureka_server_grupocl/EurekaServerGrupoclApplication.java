package com.grupocl.eureka_server_grupocl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerGrupoclApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerGrupoclApplication.class, args);
	}

}
