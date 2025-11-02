# Music App Backend (Spring Boot, Java 21, JWT auth)

This project is a backend for a simple music streaming app (simulation). Features:
- User management (register/login/profile) with roles (ROLE_USER default, ROLE_ADMIN)
- Song management (add - admin only, list, search)
- Playlist management (create, add/remove songs, view user playlists)
- Playback simulation (play, pause, resume, stop) — tracked per user
- Authentication: JWT-based (Spring Security). Roles stored in user entity.
- Uses Lombok to reduce boilerplate.

## How to run (H2 demo)
1. Java 21 + Maven installed
2. `mvn spring-boot:run`
3. H2 console: http://localhost:8080/h2-console
   JDBC URL: `jdbc:h2:mem:musicdb`

## Postgres setup
See `docs/postgres-setup.md` and `docs/schema-postgres.sql` for PostgreSQL instructions.

## Endpoints & sample curls
See `docs/endpoints-curl.md`
