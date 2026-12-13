package com.portfolio.nestdecolauncher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication(scanBasePackages = "com.portfolio")
@EnableAsync
public class NestdecoLauncherApplication {

    public static void main(String[] args) {
        SpringApplication.run(NestdecoLauncherApplication.class, args);
    }

}
