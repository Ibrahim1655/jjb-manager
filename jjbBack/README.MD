# JJB Manager — API

API REST de gestion d'un club de Jiu-Jitsu Brésilien, construite avec Spring Boot 4.2 / Java 21.  
Elle gère les membres, les cours et les réservations avec leurs règles métier.

## Lancement en une minute

Prérequis : Java 21+

```bash
./mvnw spring-boot:run
```

Swagger disponible sur : http://localhost:8080/api/swagger-ui.html

Base de données H2 en mémoire — aucune installation requise.  
Des données de démonstration sont insérées au démarrage (un membre et un cours).

## Structure du projet

```
src/main/java/com/jjbmanager/jjbBack/
├── member/      # Membres du club
├── course/      # Cours planifiés
├── booking/     # Réservations
└── common/      # Exceptions et gestionnaire d'erreurs global
```

## Routes

| Méthode | Route                      | Description                          |
|---------|----------------------------|--------------------------------------|
| POST    | /api/members               | Créer un membre                      |
| GET     | /api/members               | Lister tous les membres              |
| POST    | /api/courses               | Créer un cours                       |
| GET     | /api/courses               | Lister tous les cours                |
| GET     | /api/courses/{id}          | Détail d'un cours (places restantes) |
| POST    | /api/courses/{id}/bookings | Réserver un cours                    |
| POST    | /api/bookings/{id}/cancel  | Annuler une réservation              |

## Règles métier

- Impossible de réserver un cours déjà commencé
- Impossible de réserver deux fois le même cours pour le même membre (une annulation permet de réserver à nouveau)
- Impossible de réserver un cours complet (places restantes = capacité − réservations confirmées)
- Annulation possible jusqu'à 2h avant le début du cours

Chaque règle est couverte par un test unitaire JUnit 5 / Mockito.

## Codes HTTP

| Code | Cas                          |
|------|------------------------------|
| 201  | Création réussie             |
| 400  | Données invalides            |
| 404  | Ressource introuvable        |
| 409  | Règle métier refusée         |

## Exemples de requêtes

**Créer un membre**
```http
POST /api/members
Content-Type: application/json

{
  "firstName": "Ibrahim",
  "lastName": "Dupont",
  "email": "ibrahim@jjb.fr",
  "belt": "BLUE"
}
```

**Créer un cours**
```http
POST /api/courses
Content-Type: application/json

{
  "title": "Gi - Débutants",
  "startsAt": "2026-12-25T18:00:00",
  "capacity": 10
}
```

**Réserver un cours**
```http
POST /api/courses/1/bookings
Content-Type: application/json

{
  "memberId": 1
}
```

**Annuler une réservation**
```http
POST /api/bookings/1/cancel
```

## Stack technique

- Java 21 / Spring Boot 4.2
- Spring Data JPA + Hibernate
- Base H2 en mémoire
- Bean Validation
- Springdoc OpenAPI (Swagger UI)
- JUnit 5 + Mockito
