<img width="311" height="162" alt="image" src="https://github.com/user-attachments/assets/c030f108-1794-4ee6-acbf-3a9e1fc16992" />

# Music App Backend (Spring Boot, Java 21, JWT auth)

This project is a backend for a simple music streaming app (simulation). Features:
- User management (register/login/profile) with roles (ROLE_USER default, ROLE_ADMIN)
- Song management (add - admin only, list, search)
- Playlist management (create, add/remove songs, view user playlists)
- Playback simulation (play, pause, resume, stop) — tracked per user
- Authentication: JWT-based (Spring Security). Roles stored in user entity.
- Uses Lombok to reduce boilerplate.


🎵 Music App Backend (Spring Boot, Java 21, JWT Auth)

A robust backend for a music streaming platform, built with Spring Boot and JWT-based authentication.
This project simulates core streaming features like user management, playlists, and playback control — following clean architecture and design principles.

🚀 Features

👤 User Management
Register, login, and manage profile
Role-based access (ROLE_USER by default, ROLE_ADMIN for privileged operations)
Secure password handling with BCrypt
JWT authentication & authorization integrated with Spring Security

🎶 Song Management
Add, update, or delete songs (Admin only)
View all songs or search by title/artist

🎧 Playlist Management
Create personal playlists
Add or remove songs dynamically
View all user playlists

▶️ Playback Simulation
Play, pause, resume, and stop songs (tracked per user)
Simple state management mimicking real streaming behavior

🧠 Architecture & Design
Spring Boot (3.5.7) with Java 21
Spring Security + JWT for authentication
H2 / PostgreSQL for persistence
Lombok to reduce boilerplate
Layered architecture: Controller → Service → Repository → Entity

💡 Design Patterns Used

Singleton Pattern:
Used for core utility components (e.g., JWT Utility, Playback Manager) to ensure a single shared instance across the application.

Factory Pattern:
Used for centralized object creation — e.g., creating user roles or song entities dynamically based on type or role logic.
This makes the system extensible and decoupled from direct instantiation logic.

🧩 Tech Stack
Layer	Technology
Backend	Spring Boot, Java 21
Security	Spring Security, JWT
Database	H2 (dev) / PostgreSQL (prod)
ORM	Spring Data JPA
Build Tool	Maven
IDE	IntelliJ IDEA / VS Code
Tools	Lombok, ModelMapper
⚙️ Default Config
Server: http://localhost:8080/songsApp
H2 Console: http://localhost:8080/songsApp/h2-console
JDBC URL: jdbc:h2:mem:musicdb


## How to run (H2 demo)
1. Java 21 + Maven installed
2. `mvn spring-boot:run`
3. H2 console: http://localhost:8080/h2-console
   JDBC URL: `jdbc:h2:mem:musicdb`

## Postgres setup
See `docs/postgres-setup.md` and `docs/schema-postgres.sql` for PostgreSQL instructions.

## Endpoints & sample curls
See `docs/endpoints-curl.md`


🧰 Setup

Clone repository
git clone https://github.com/your-username/music-app-backend.git
cd music-app-backend
Build & run
mvn spring-boot:run


📘 Summary

This project demonstrates:
Secure role-based authentication using JWT
Scalable backend design using Singleton & Factory patterns
Clean layered structure following best practices
Extensible foundation for future music-related features (like favorites, lyrics, and recommendations)
