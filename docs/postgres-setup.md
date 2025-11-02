# PostgreSQL Setup (for this project)

1. Create database and enable pgcrypto (optional for password hashing in SQL):
```sql
CREATE DATABASE musicapp;
\c musicapp
-- optional extension
CREATE EXTENSION IF NOT EXISTS pgcrypto;
```

2. Use the schema file `schema-postgres.sql` to create tables:
```bash
psql -d musicapp -f schema-postgres.sql
```

3. To create an admin user (password hashed with bcrypt using pgcrypto):
```sql
INSERT INTO role (name) VALUES ('ROLE_USER'), ('ROLE_ADMIN');

-- if pgcrypto available:
INSERT INTO app_user (name,email,password) VALUES ('admin','admin@example.com', crypt('adminpass', gen_salt('bf')));

-- link role:
INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM app_user u, role r WHERE u.email='admin@example.com' AND r.name='ROLE_ADMIN';
```

If you prefer, start the app with H2, register a user via API, then promote via SQL by inserting into `user_roles`.
