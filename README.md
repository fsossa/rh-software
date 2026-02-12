# RHSoftware Prototype (Spring Boot + Angular + PostgreSQL)

Prototype RH pour la gestion des collaborateurs (nettoyage, jardinage, bricolage).

## Prerequis
- Java 17+
- Maven 3.9+
- Node 20+ / npm
- Docker

## 1) Lancer PostgreSQL
```bash
docker compose up -d
```

## 2) Lancer le backend
```bash
cd backend
mvn spring-boot:run
```
API: http://localhost:8080/api/collaborateurs

## 3) Lancer le frontend
```bash
cd frontend
npm install
npm start
```
UI: http://localhost:4200

## Variables backend
- `DB_URL` (default: `jdbc:postgresql://localhost:5432/rhdb`)
- `DB_USER` (default: `rhuser`)
- `DB_PASSWORD` (default: `rhpass`)
