package com.portfolio.nestdecolauncher.infrastructure.openapi;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "open-api")
public record OpenApiConfigProperties(
        @Valid @NotNull Info info,
        @Valid @NotNull Server servers
) {
    public record Info(
            @NotBlank String title,
            @NotBlank String version,
            @NotBlank String description
    ){}

    public record Server(
            @NotBlank String url,
            @NotBlank String description
    ){}
}
