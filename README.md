
# Catálogo de Cursos — Spring Boot (Gradle) + Docker

Sistema web (Thymeleaf + Spring Boot + JPA/MySQL) com:
- Página inicial com **menu de categorias** + **busca por curso**
- Cards de **Cursos** (público) e **detalhe do curso**
- **Login** simples (sessão) e **área administrativa** `/admin` com CRUD de **Cursos**, **Professores** e **Categorias**
- **Seed** de dados de exemplo carregado automaticamente no primeiro start do MySQL via Docker

## Tech
- Java 22, Spring Boot 3, Thymeleaf, Spring Data JPA, MySQL
- Gradle
- Docker / Docker Compose

## Login (admin)
- **Usuário:** `admin`
- **Senha:** `admin123`

Após logar em `/login`, acesse `/admin` para gerenciar cursos, professores e categorias.
Publicamente, a home mostra **somente os cursos**, com **menu de categorias** e **busca**.

## Como rodar com Docker (recomendado)
```bash
docker compose down -v   # opcional: limpar dados anteriores
docker compose up --build
# App:    http://localhost:8080/
# Login:  http://localhost:8080/login  (admin/admin123)
```

> O serviço `db` monta `./sql` em `/docker-entrypoint-initdb.d`, executando `schema.sql` + `seed.sql` no primeiro start.

## Execução local (sem Docker)
1) Configure `src/main/resources/application.properties` (usuário/senha do seu MySQL)
2) Crie o banco/tabelas:
```bash
mysql -u root -p < sql/schema.sql
mysql -u root -p devweb2 < sql/seed.sql
```
3) Suba a app:
```bash
gradle bootRun
# ou ./gradlew bootRun
```

## Endpoints úteis
- Home / Catálogo: `GET /` (menu de categorias, busca `?q=`)
- Cursos por categoria: `GET /categoria/{id}`
- Detalhe do curso: `GET /curso/{id}`
- Login: `GET /login`, `POST /login`, `GET /logout`
- Admin dashboard: `GET /admin`
- Admin CRUD: `/admin/cursos`, `/admin/professores`, `/admin/categorias`

## Licença (MIT)
Copyright (c) 2025 Veronica Ferreira
Permissão concedida gratuitamente [...] (ver arquivo).
