package com.mescloud.registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class MesRegistryApplication {

    public static void main(String[] args) {
        SpringApplication.run(MesRegistryApplication.class, args);
    }
}
