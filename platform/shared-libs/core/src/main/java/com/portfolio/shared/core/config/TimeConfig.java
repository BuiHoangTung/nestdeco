package com.portfolio.shared.core.config;


import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;


@Configuration
@EnableConfigurationProperties({TimeProperties.class})
public class TimeConfig {
    private final TimeProperties timeProperties;

    public TimeConfig(TimeProperties timeProperties) {
        this.timeProperties = timeProperties;
    }

    @Bean
    Clock clock(TimeProperties timeProperties) {
        return Clock.system(timeProperties.timeZone());
    }
}
