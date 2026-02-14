package com.grupocl.proveedor_service_grupocl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ProveedorServiceGrupoclApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProveedorServiceGrupoclApplication.class, args);
    }
}
