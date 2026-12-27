package com.portfolio.shared.core.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.ZoneId;

@ConfigurationProperties(prefix = "nestdeco.time")
public record TimeProperties(ZoneId timeZone) {}
