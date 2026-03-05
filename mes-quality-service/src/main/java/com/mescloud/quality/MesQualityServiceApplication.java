package com.mescloud.quality;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MesQualityServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MesQualityServiceApplication.class, args);
    }
}
