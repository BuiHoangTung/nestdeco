package com.portfolio.nestdecolauncher.infrastructure.openapi;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@EnableConfigurationProperties({
        OpenApiConfigProperties.class
})
public class OpenApiConfiguration {
    private final OpenApiConfigProperties openApiConfigProperties;

    public OpenApiConfiguration(OpenApiConfigProperties openApiConfigProperties) {
        this.openApiConfigProperties = openApiConfigProperties;
    }

    @Bean
    public OpenAPI openAPI() {
        OpenApiConfigProperties.Info info = this.openApiConfigProperties.info();
        OpenApiConfigProperties.Server server = this.openApiConfigProperties.servers();

        return new OpenAPI()
                .info(new Info()
                        .title(info.title())
                        .version(info.version())
                        .description(info.description())
                )
                .servers(
                        List.of(new Server().url(server.url()).description(server.description()))
                );
    }
}
