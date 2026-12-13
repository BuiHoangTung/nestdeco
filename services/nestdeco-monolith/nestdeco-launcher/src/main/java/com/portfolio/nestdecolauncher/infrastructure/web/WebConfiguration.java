package com.portfolio.nestdecolauncher.infrastructure.web;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.accept.ApiVersionParser;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Configuration
public class WebConfiguration implements WebMvcConfigurer {
    private static final Pattern VERSION_PATTERN = Pattern.compile("^v(\\d+)$");

    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {
        configurer
                .usePathSegment(1)
                .setDefaultVersion("v1")
                .setVersionParser(new ApiVersionParser<Integer>() {
                    @Override
                    public Integer parseVersion(String version) {
                        Matcher matcher = VERSION_PATTERN.matcher(version);
                        if(!matcher.matches()) {
                            throw new IllegalArgumentException("Invalid api version");
                        }
                        return Integer.valueOf(matcher.group(1));
                    }
                });
    }
}
