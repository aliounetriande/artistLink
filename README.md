# ArtistLink

A REST API that lets musical artists manage their link-in-bio page. Think Linktree but built from scratch as a backend engineering project.

## What it does

Artists can create a profile, add links (Spotify, YouTube, merch, tickets...), and track how many times each link gets clicked. There's a public profile endpoint that any frontend can call to render an artist's page.

## Stack

Java 21 · Spring Boot 3 · PostgreSQL · Redis · Docker · Flyway · JWT · Swagger

## Run it locally
```bash
git clone https://github.com/ton-username/artistlink.git
cd artistlink

docker compose up -d
cd artistlink
mvn spring-boot:run
```

Swagger UI → http://localhost:8080/swagger-ui

## Endpoints

**Public**
```
GET  /api/v1/profile/{slug}         → full artist profile + links + click counts
GET  /api/v1/artists                → paginated artist list
GET  /api/v1/links/artist/{id}      → artist links
POST /api/v1/links/{id}/click       → track a click (increments Redis counter)
POST /api/v1/auth/register          → create account
POST /api/v1/auth/login             → get JWT token
```

**Private (JWT required)**
```
POST/PUT/DELETE /api/v1/artists/**
POST/PUT/DELETE /api/v1/links/**
```

## A few things worth mentioning

Click counters live in Redis, not PostgreSQL — fast increments, no DB pressure. When a link or artist gets deleted, the Redis keys are cleaned up explicitly before the SQL delete so nothing is left orphaned.

Schema changes go through Flyway migrations. No Hibernate auto-DDL anywhere.

The public profile endpoint returns a separate DTO that strips internal IDs and timestamps — anonymous users only see what they need.

---

# ArtistLink (FR)

Une API REST qui permet aux artistes musicaux de gérer leur page link-in-bio. Comme Linktree, mais construit from scratch comme projet de portfolio backend.

## Ce que ça fait

Un artiste crée son profil, ajoute ses liens (Spotify, YouTube, merch, billetterie...), et suit le nombre de clics sur chaque lien. Un endpoint public permet à n'importe quel frontend d'afficher la page d'un artiste.

## Stack

Java 21 · Spring Boot 3 · PostgreSQL · Redis · Docker · Flyway · JWT · Swagger

## Lancer en local
```bash
git clone https://github.com/ton-username/artistlink.git
cd artistlink

docker compose up -d
cd artistlink
mvn spring-boot:run
```

Swagger UI → http://localhost:8080/swagger-ui

## Endpoints

**Publics**
```
GET  /api/v1/profile/{slug}         → profil complet + liens + compteurs de clics
GET  /api/v1/artists                → liste paginée des artistes
GET  /api/v1/links/artist/{id}      → liens d'un artiste
POST /api/v1/links/{id}/click       → enregistrer un clic (incrémente le compteur Redis)
POST /api/v1/auth/register          → créer un compte
POST /api/v1/auth/login             → obtenir un token JWT
```

**Privés (token JWT requis)**
```
POST/PUT/DELETE /api/v1/artists/**
POST/PUT/DELETE /api/v1/links/**
```

## Quelques choix techniques

Les compteurs de clics vivent dans Redis, pas dans PostgreSQL — incréments rapides, pas de pression sur la base. Quand un lien ou un artiste est supprimé, les clés Redis sont nettoyées explicitement avant le DELETE SQL pour éviter les données orphelines.

Les migrations de schéma passent par Flyway. Aucun auto-DDL Hibernate.

L'endpoint public retourne un DTO séparé qui masque les IDs internes et les timestamps — un visiteur anonyme voit uniquement ce dont il a besoin.