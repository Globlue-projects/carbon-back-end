package com.globlue.nexacarbon.mrv.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI 3.0 / Swagger configuration.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI mrvOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Nexa Carbon MRV Engine API")
                .description("Monitoring, Reporting & Verification engine for carbon credit platform")
                .version("1.0.0")
                .contact(new Contact()
                    .name("Nexa Carbon")
                    .url("https://www.globlue.com"))
                .license(new License()
                    .name("Apache 2.0")
                    .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
