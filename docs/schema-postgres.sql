-- PostgreSQL schema for Music App

CREATE TABLE role (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE app_user (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(150),
  email VARCHAR(200) UNIQUE,
  password VARCHAR(255) NOT NULL
);

CREATE TABLE user_roles (
  user_id BIGINT NOT NULL,
  role_id BIGINT NOT NULL,
  PRIMARY KEY (user_id, role_id),
  FOREIGN KEY (user_id) REFERENCES app_user(id),
  FOREIGN KEY (role_id) REFERENCES role(id)
);

CREATE TABLE song (
  id BIGSERIAL PRIMARY KEY,
  title VARCHAR(300),
  artist VARCHAR(200),
  genre VARCHAR(100),
  duration_seconds INT
);

CREATE TABLE playlist (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(300),
  user_id BIGINT,
  FOREIGN KEY (user_id) REFERENCES app_user(id)
);

CREATE TABLE playlist_songs (
  playlist_id BIGINT NOT NULL,
  song_id BIGINT NOT NULL,
  PRIMARY KEY (playlist_id, song_id),
  FOREIGN KEY (playlist_id) REFERENCES playlist(id),
  FOREIGN KEY (song_id) REFERENCES song(id)
);

CREATE TABLE playback (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT,
  current_song_id BIGINT,
  state VARCHAR(20)
);
