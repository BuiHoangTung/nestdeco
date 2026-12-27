package com.portfolio.nestdecolauncher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.portfolio")
public class NestdecoLauncherApplication {

    public static void main(String[] args) {
        SpringApplication.run(NestdecoLauncherApplication.class, args);
    }

}
