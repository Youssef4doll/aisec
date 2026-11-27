package com.example.gateway;

import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Partie 3 - Question 3 : stratégie Random appliquée uniquement au service Candidat.
 * Activer avec le profil "random" ; sans lui, tous les services restent en Round Robin (Question 2.b).
 */
@Configuration
@Profile("random")
@LoadBalancerClient(name = "candidat", configuration = CandidatLoadBalancerConfig.class)
public class LoadBalancerConfig {
}
