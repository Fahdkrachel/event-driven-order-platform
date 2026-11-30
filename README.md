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

Lancez les commandes depuis la racine du dépôt dans cet ordre : Eureka, puis le Config Server, puis la Gateway. Attendez que chaque service réponde sur son port avant de passer au suivant.

```powershell
./mvnw -pl discovery-service spring-boot:run
./mvnw -pl config-service spring-boot:run
./mvnw -pl gateway-service spring-boot:run
```

Le Config Server lit les fichiers locaux de `config-repo/`. Les clients utilisent les noms d'application (`customer-command`, `inventory-query`, etc.) pour charger leur port et leurs paramètres Eureka.
La Gateway écoute sur `http://localhost:8888`, utilise des routes `lb://` et accepte les appels navigateur depuis `http://localhost:4200`.

## Sécurité

Le realm Keycloak `order-platform` est importé par l'infrastructure locale sur `http://localhost:8180`. Le client public `frontend` utilise Authorization Code avec PKCE S256 ; `gateway` représente la ressource API. Configurez les rôles realm `USER` ou `ADMIN` sur les comptes depuis l'interface d'administration. La Gateway et tous les services backend valident les JWT du realm : les lectures demandent `USER` ou `ADMIN`, les écritures demandent `ADMIN`, et seuls les health checks sont publics. Aucun compte d'utilisateur ni secret de client n'est inclus dans le dépôt.

## Frontend Angular

Le frontend se trouve dans `frontend/`. Avec Node.js (version 22.12 ou ultérieure) et npm :

```powershell
cd frontend
npm install
npm start
```

Ouvrez `http://localhost:4200`. Les appels HTTP passent par la Gateway (`http://localhost:8888/api`). Connectez-vous avec un compte Keycloak portant le rôle `USER` pour consulter les données, ou `ADMIN` pour créer clients, catégories, produits et commandes. Le dashboard écoute le flux SSE protégé des statistiques calculées par Kafka Streams.

## Décisions

- Le dépôt utilise un parent Maven agrégateur et un module `common-api` pour partager les commandes, événements et enums entre services.
- Spring Boot 3.5.16 et Spring Cloud 2025.0.3 sont gérés ensemble dans le parent Maven ; Axon Framework est fixé à 4.10.3.
- Les commandes et événements partagés résident dans `common-api`; les événements sont des records immuables et les commandes portent leur identifiant d'agrégat Axon.
- Les événements de domaine sont publiés vers Kafka par un processeur de suivi Axon dans chaque command side. Les topics sont `customer-events`, `inventory-events` et `order-events`. Le message est le record d'événement encodé en JSON ; la clé Kafka est l'identifiant de l'agrégat, avec les en-têtes `event-id`, `event-type` et `content-type: application/json`. Les producteurs attendent l'accusé de réception du broker avant de valider le traitement Axon ; les tokens de ces processeurs sont stockés dans MySQL.
- Les remises de commande sont exprimées en pourcentage entre 0 et 100. Le total est calculé avec `BigDecimal`, puis arrondi à deux décimales (`HALF_UP`). Le service `order-command` vérifie l'existence du client par la requête Axon partagée `CustomerExistsQuery`.
- `analytics-service` lit `order-events`, déduplique sur l'identifiant Axon de l'événement, et calcule le nombre de commandes ainsi que leur total par fenêtre fixe de cinq secondes. Le dashboard peut lire les dernières fenêtres via `GET /analytics/orders/windows` ou s'abonner aux mises à jour SSE via `GET /analytics/orders/stream`.
- Le frontend Angular est une application autonome servie en développement sur le port 4200. L'authentification utilise OIDC Authorization Code + PKCE ; la Gateway est l'unique base URL des appels API. Les écritures sont masquées dans l'interface pour les rôles sans `ADMIN`, et restent protégées côté serveur.
