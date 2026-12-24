# JJB Manager

API REST de gestion d'un club de jiu-jitsu brésilien, en **Java 21** et **Spring Boot 4.2** : membres, cours et réservations, avec leurs règles métier.

Projet personnel en cours de développement. Le back est dans [`jjbBack/`](jjbBack/), l'interface web en **Angular 20** (en cours) est dans [`jjbFront/`](jjbFront/).

## Fonctionnalités

- Créer et lister les membres du club (nom, e-mail unique, ceinture)
- Créer et consulter les cours, avec le nombre de places restantes
- Réserver un cours et annuler une réservation

**Règles métier des réservations**

- Pas de réservation si le cours a déjà commencé, s'il est complet ou s'il est déjà réservé par le membre
- Annulation possible jusqu'à 2 h avant le début du cours

## Points techniques

- Code découpé par fonctionnalité : `member`, `course`, `booking`, `common`
- DTO en `record`, validés avec Bean Validation
- Erreurs centralisées avec `@RestControllerAdvice` et `ProblemDetail` (404 et 409)
- `Clock` injectée dans le service de réservation pour tester les règles liées au temps
- Tests unitaires des règles de réservation avec JUnit 5 et Mockito
- Documentation de l'API avec Swagger UI

**Stack :** Java 21, Spring Boot 4.2, Spring Data JPA, H2, springdoc-openapi, JUnit 5, Mockito, Maven

## Lancer le projet

Prérequis : Java 21 ou plus. La base H2 est en mémoire, il n'y a rien à installer.

```bash
git clone https://github.com/Ibrahim1655/jjb-manager.git
cd jjb-manager/jjbBack
./mvnw spring-boot:run
```

Swagger UI : http://localhost:8080/api/swagger-ui.html

Lancer les tests :

```bash
./mvnw test
```

Lancer l'interface web, dans un second terminal (Node.js requis, le back doit tourner) :

```bash
cd jjb-manager/jjbFront
npm install
npm start
```

Interface : http://localhost:4200/members

## API

| Méthode | Route | Rôle |
| --- | --- | --- |
| GET, POST | `/api/members` | Lister, créer un membre |
| GET, POST | `/api/courses` | Lister, créer un cours |
| GET | `/api/courses/{id}` | Détail d'un cours et places restantes |
| POST | `/api/courses/{id}/bookings` | Réserver un cours |
| POST | `/api/bookings/{id}/cancel` | Annuler une réservation |

Des exemples de requêtes sont dans le [README du back](jjbBack/README.MD).
