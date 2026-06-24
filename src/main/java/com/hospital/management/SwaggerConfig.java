package com.hospital.management;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Hospital Management System API",
        version = "1.0",
        description = "REST APIs for Hospital Management",
        contact = @Contact(
            name = "Sathish Kumar",
            email = "sathish@gmail.com"
        )
    )
)
public class SwaggerConfig {
}