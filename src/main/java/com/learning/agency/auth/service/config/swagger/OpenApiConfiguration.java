package com.learning.agency.auth.service.config.swagger;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfiguration {

    private static final String SECURITY_SCHEMA_NAME = "bearerAuth";

    @Bean
    public OpenAPI swaggerConfiguration(){
        Server server = new Server();
        server.setUrl("http://localhost:8080");
        server.setDescription("Development");

        Contact contact = new Contact();
        contact.setName("Stutya Mallick");
        contact.setEmail("stutya.mallick@gmail.com");

        Info info = new Info()
                .title("Spring Security JWT").version("1.0").description("").contact(contact);

        SecurityScheme bearerScheme = new SecurityScheme()
                .name(SECURITY_SCHEMA_NAME)
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT");

        SecurityRequirement securityRequirement = new SecurityRequirement().addList(SECURITY_SCHEMA_NAME);

        return new OpenAPI()
                .info(info)
                .servers(List.of(server))
                .components(new Components().addSecuritySchemes(SECURITY_SCHEMA_NAME, bearerScheme))
                .addSecurityItem(securityRequirement);

    }
}
