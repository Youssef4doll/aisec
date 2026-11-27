package com.example.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Méthode 1 (classe de configuration) des Parties 2 et 3.
 * Activer avec --spring.profiles.active=java-static ou java-dynamic.
 * Par défaut, les routes viennent du fichier properties (Méthode 2).
 */
@Configuration
public class RouteConfig {

	// Partie 2 - configuration statique : la Gateway pointe directement vers le microservice
	@Bean
	@Profile("java-static")
	public RouteLocator staticRoutes(RouteLocatorBuilder builder) {
		return builder.routes()
				.route("Candidat", r -> r.path("/candidat/**")
						.uri("http://localhost:8081"))
				.route("Job", r -> r.path("/jobs/**")
						.uri("http://localhost:8082"))
				.build();
	}

	// Partie 3 - configuration dynamique : l'instance est choisie via Eureka (lb://)
	@Bean
	@Profile("java-dynamic")
	public RouteLocator dynamicRoutes(RouteLocatorBuilder builder) {
		return builder.routes()
				.route("Candidat", r -> r.path("/candidat/**")
						.uri("lb://candidat"))
				.route("Job", r -> r.path("/jobs/**")
						.uri("lb://job"))
				.build();
	}

}
