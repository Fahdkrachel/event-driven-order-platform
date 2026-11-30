# Event Driven Order Platform

Plateforme distribuée de gestion de commandes, construite en micro-services Java/Spring. Le projet utilise l'Event Sourcing et CQRS : Axon Server conserve les événements, tandis que des projections alimentent les modèles de lecture.

## Stack prévue

- Java 21 et Maven multi-modules
- Spring Boot 3.5.x, Spring Cloud 2025.0.x et Axon Framework 4.10.x
- Axon Server, Kafka, MySQL 8 et Keycloak
- Angular pour l'interface

## Démarrage

Le dépôt est construit progressivement. Les instructions de démarrage de l'infrastructure et des services seront ajoutées avec leurs tâches respectives.

```powershell
./mvnw verify
```

## Décisions

- Le dépôt utilise un parent Maven agrégateur et un module `common-api` pour partager les commandes, événements et enums entre services.
- Les versions de Spring Boot, Spring Cloud et Axon Framework seront fixées ensemble dans le parent au moment de l'intégration des services.
