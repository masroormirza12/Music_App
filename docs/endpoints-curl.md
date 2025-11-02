# API Endpoints & curl examples

## Register
curl --location 'http://localhost:8080/songsApp/api/auth/register' \
--header 'Content-Type: application/json' \
--data-raw '{
"name": "Akhil",
"password": "pass123",
"email": "Akhil@example.com",
"role": "ADMIN"
}'

## Login
curl --location 'http://localhost:8080/songsApp/api/auth/login' \
--header 'Content-Type: application/json' \
--data-raw '{
"password": "pass123",
"email": "john@example.com"
}'

## User Profile

curl --location 'http://localhost:8080/songsApp/api/users/2/profile'\
//Pass user token along too 

## View Songs
http://localhost:8080/songsApp/api/songs
//Pass user token along too

## Add song (admin)

curl --location 'http://localhost:8080/songsApp/api/admin/songs' \
--header 'Content-Type: application/json' \
--header 'Authorization: Bearer <JWT_TOKEN>' \
--data '{
"title": "You",
"artist": "Ed",
"genre": "classical",
"durationSeconds" : 100
}'


## PlayList
curl --location 'http://localhost:8080/songsApp/api/playlists?userId=1' \
--header 'Content-Type: application/json' \
--data '{
"name" :"Relax"
}'

## Add Song in playList
curl --location 'http://localhost:8080/songsApp/api/playlists/1/songs' \
--header 'Content-Type: application/json' \
--data '{
"songId" :4
}'


## Playback
curl -X POST "http://localhost:8080/api/playback/play/1?userId=2" -H "Authorization: Bearer <token>"
