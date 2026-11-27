# Atelier n°6 – API Gateway : réponses et rendus

## Partie 3 – Question 2.b : algorithme de load balancing par défaut

**Réponse : Round Robin** (`RoundRobinLoadBalancer` de Spring Cloud LoadBalancer).

Test : deux instances de Candidat (ports 8081 et 8091), puis 10 appels à
`GET http://localhost:8085/candidat/hello`. La ligne `url chosen` du filtre
`ReactiveLoadBalancerClientFilter` montre l'instance choisie pour chaque requête :

```
url chosen: http://172.20.10.3:8091/candidat/hello
url chosen: http://172.20.10.3:8081/candidat/hello
url chosen: http://172.20.10.3:8091/candidat/hello
url chosen: http://172.20.10.3:8081/candidat/hello
...
```

Les instances sont choisies **à tour de rôle**, strictement en alternance : c'est le Round Robin.
Logs complets : [logs-round-robin.txt](logs-round-robin.txt).

Pour voir cette ligne, `application.properties` de la Gateway contient, en plus des deux lignes de l'énoncé :

```properties
logging.level.org.springframework.cloud.gateway.filter.ReactiveLoadBalancerClientFilter=TRACE
```

## Partie 3 – Question 3 : autres algorithmes et test de Random

### Algorithmes existants

| Algorithme | Principe | Disponible dans |
|---|---|---|
| Round Robin | Les instances sont choisies à tour de rôle (par défaut) | Spring Cloud LoadBalancer |
| Random | Une instance tirée au hasard à chaque requête | Spring Cloud LoadBalancer |
| Weighted | Choix proportionnel à un poids déclaré par instance (`withWeighted()`) | Spring Cloud LoadBalancer |
| Zone Preference | Préférer les instances de la même zone (`withZonePreference()`) | Spring Cloud LoadBalancer |
| Health Check | Ne garder que les instances saines (`withHealthChecks()`) | Spring Cloud LoadBalancer |
| Same Instance / Sticky Session | Renvoyer un client vers la même instance (`withSameInstancePreference()`, `withRequestBasedStickySession()`) | Spring Cloud LoadBalancer |
| Weighted Response Time | Favoriser les instances qui répondent le plus vite | Netflix Ribbon (historique) |
| Zone Avoidance | Éviter les zones en difficulté | Netflix Ribbon (historique) |
| Best Available / Availability Filtering | Éviter les instances surchargées ou en panne | Netflix Ribbon (historique) |

### Configuration de Random pour Candidat uniquement

`gateway/src/main/java/com/example/gateway/LoadBalancerConfig.java` :

```java
@Configuration
@Profile("random")
@LoadBalancerClient(name = "candidat", configuration = CandidatLoadBalancerConfig.class)
public class LoadBalancerConfig {
}
```

`gateway/src/main/java/com/example/gateway/CandidatLoadBalancerConfig.java` (sans `@Configuration`,
sinon elle serait scannée et appliquée à tous les services) :

```java
@Bean
public ReactorLoadBalancer<ServiceInstance> randomLoadBalancer(
        Environment environment, LoadBalancerClientFactory factory) {
    String name = environment.getProperty(LoadBalancerClientFactory.PROPERTY_NAME);
    return new RandomLoadBalancer(
            factory.getLazyProvider(name, ServiceInstanceListSupplier.class), name);
}
```

Le profil `random` permet de passer d'une stratégie à l'autre sans changer le code :

```bash
java -jar target/gateway-0.0.1-SNAPSHOT.jar --spring.profiles.active=random
```

### Résultat

12 appels à `GET http://localhost:8085/candidat/hello` avec le profil `random` :

```
8091 8091 8081 8091 8091 8091 8091 8091 8081 8091 8081 8081
```

L'ordre n'est plus alternant : la même instance peut être choisie plusieurs fois de suite.
C'est le comportement de Random. Les autres services (Job, Meeting, Notification) restent en Round Robin.
Logs complets : [logs-random.txt](logs-random.txt).

## Partie 4 – Rendus

- Portail Swagger unifié : http://localhost:8085/swagger-ui.html (captures : [Candidat](swagger-gateway-candidat.jpg), [Job](swagger-gateway-job.jpg))
- Collection Postman : [Atelier-API-Gateway.postman_collection.json](Atelier-API-Gateway.postman_collection.json)
  (Postman → Import → choisir ce fichier, puis Run collection)

## Bonus – Circuit Breaker

Avec les deux instances de Candidat arrêtées, les 3 premiers appels échouent puis le circuit passe à **OPEN** :
la Gateway ne contacte plus Candidat et renvoie directement la réponse de repli
`{"message": "Service Candidat temporairement indisponible", "degraded": true}`.
Détail : [logs-circuit-breaker.txt](logs-circuit-breaker.txt).
