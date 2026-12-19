# Gestion-Projet-PV

Application de gestion de projets d'installation et de maintenance photovoltaïques, en microservices.

## Architecture (validée)

| Module | Port | Rôle |
| --- | --- | --- |
| Identity-Service | 8081 | utilisateurs, rôles, authentification JWT |
| Demande-Service | 8082 | demandes, affectation, étude, devis |
| Intervention-Service | 8083 | interventions, pièces, techniciens, clôture |
| Gateway-Service | 8080 | point d'entrée unique, validation JWT |
| Discovery-Service | 8761 | Eureka |

## Stack
- Java 21, Spring Boot 4.2.1, Spring Data JPA + REST, Spring Security + JWT (jjwt 0.12.6)
- H2 (dev) / Postgres (prod), Lombok
- Docker, GitHub Actions, GHCR
- Angular 22 (frontend), Spring Cloud Gateway + Eureka

## Lancer en local

```bash
docker compose up --build -d     # les 5 services
```

Ou dans IntelliJ, démarrer dans l'ordre : `Discovery-Service` (8761) → `Identity-Service` (8081), `Demande-Service` (8082), `Intervention-Service` (8083) → `Gateway-Service` (8080).

Toutes les requêtes passent par le gateway : `http://localhost:8080`.

## Authentification

Login par **téléphone OU email OU nom** :

```bash
curl -X POST http://localhost:8081/auth/login \
  -H "Content-Type: application/json" \
  -d '{"login":"med@gmail.com","password":"med9957"}'
```

Réponse : `{ "token": "...", "nom": "med", "role": "Client", ... }`.

Comptes de démonstration (créés au démarrage) :

| login | password | role |
| --- | --- | --- |
| admin@pv.ma / 0600000001 / Admin | admin123 | Admin |
| chef@pv.ma / 0600000002 / Chef | chef123 | ChefProjet |
| tech@pv.ma / 0600000003 / Tech | tech123 | Technician |
| med@gmail.com / 0612345678 / med | med9957 | Client |

## Endpoints

| URL | Description |
| --- | --- |
| POST /auth/login | connexion |
| POST /auth/register | inscription client |
| GET /users | utilisateurs (Spring Data REST, protégé) |
| GET /actuator/health | santé |
| /h2-console | console H2 (JDBC `jdbc:h2:mem:users-db`, user `sa`) |

## Docker

```bash
docker compose up --build -d
docker compose logs -f
docker compose down
```

## Frontend (Angular)

```bash
cd frontend
npm install
npm start          # http://localhost:4200 (proxy /api -> http://localhost:8080)
```

Écrans : connexion, espace client (créer/voir demandes), espace admin (affecter), espace chef de projet (étude + devis + accepter/rejeter + créer intervention), espace technicien (démarrer/clôturer).

Comptes de test : voir la section « Authentification » ci-dessus.

## CI/CD

- `.github/workflows/ci.yml` : `mvn verify` + build Docker, matrice sur les 5 services (push/PR sur `main`/`develop`).
- `.github/workflows/docker-publish.yml` : publication image `ghcr.io/<owner>/identity-service` sur `main` et tags `v*`.

## Git

Branches : `main` (stable), `develop` (intégration), `feature/<nom>`. Conventional Commits (`feat:`, `fix:`, `ci:`, `docs:`).
