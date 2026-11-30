# Event Driven Order Platform

Plateforme distribuée de gestion de commandes, construite en micro-services Java/Spring. Le projet utilise l'Event Sourcing et CQRS : Axon Server conserve les événements, tandis que des projections alimentent les modèles de lecture.

## Stack prévue

- Java 21 et Maven multi-modules
- Spring Boot 3.5.16, Spring Cloud 2025.0.3 et Axon Framework 4.10.3
- Axon Server, Kafka, MySQL 8 et Keycloak
- Angular pour l'interface

## Démarrage

Le dépôt est construit progressivement. Les instructions de démarrage de l'infrastructure et des services seront ajoutées avec leurs tâches respectives.

```powershell
./mvnw verify
```

## Services techniques

Lancez Eureka et le Config Server dans deux terminaux distincts depuis la racine du dépôt :

```powershell
./mvnw -pl discovery-service spring-boot:run
./mvnw -pl config-service spring-boot:run
```

Le Config Server lit les fichiers locaux de `config-repo/`. Les clients utilisent les noms d'application (`customer-command`, `inventory-query`, etc.) pour charger leur port et leurs paramètres Eureka.

## Décisions

- Le dépôt utilise un parent Maven agrégateur et un module `common-api` pour partager les commandes, événements et enums entre services.
- Spring Boot 3.5.16 et Spring Cloud 2025.0.3 sont gérés ensemble dans le parent Maven ; Axon Framework est fixé à 4.10.3.
- Les commandes et événements partagés résident dans `common-api`; les événements sont des records immuables et les commandes portent leur identifiant d'agrégat Axon.
