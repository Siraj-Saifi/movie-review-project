package com.movie.shoutreview.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI movieReviewOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ShoutReview - Movie Review API")
                        .version("1.0.0")
                        .description("A comprehensive movie review application API for managing movies, reviews, and users.")
                        .contact(new Contact()
                                .name("Sirajuddin")
                                .email("mdsirajsaifi1@gamil.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(Arrays.asList(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Development Server")
                ));
    }
}