package com.example.gestionimmobilier.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    servers = {
        @Server(url = "http://localhost:8080", description = "Serveur de développement")
    }
)
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API de Gestion Immobilière")
                .version("1.0.0")
                .description("""
                    API REST pour la gestion d'une agence immobilière.
                    
                    Fonctionnalités :
                    - Gestion des utilisateurs (Admin, Agent)
                    - Gestion des clients
                    - Gestion des biens immobiliers
                    - Gestion des ventes et locations
                    - Gestion des paiements et échéanciers
                    - Tableaux de bord et statistiques
                    """)
                .contact(new Contact()
                    .name("Lameck")
                    .email("lameckikurakure@gmail.com")
                    .url("https://github.com/lameckikurakure-hub"))
                .license(new License()
                    .name("MIT License")
                    .url("https://opensource.org/licenses/MIT"))
            )
            .addSecurityItem(new SecurityRequirement().addList("BearerToken"))
            .components(new io.swagger.v3.oas.models.Components()
                .addSecuritySchemes("BearerToken", 
                    new SecurityScheme()
                        .name("Authorization")
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")
                        .description("Entrez votre token JWT : Bearer [token]")
                )
            );
    }
}