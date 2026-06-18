-- Minimal schema + test data for integration tests with Testcontainers
DROP TABLE IF EXISTS tracks, albums, artists CASCADE;

CREATE TABLE artists
(
    artist_id      SERIAL PRIMARY KEY,
    artist_name    VARCHAR(150) NOT NULL,
    artist_country CHAR(2)
);

CREATE TABLE albums
(
    album_id    SERIAL PRIMARY KEY,
    artist_id   INT          NOT NULL,
    label_id    INT,
    album_title VARCHAR(200) NOT NULL,
    album_year  SMALLINT     NOT NULL,
    FOREIGN KEY (artist_id) REFERENCES artists (artist_id)
);

CREATE TABLE tracks
(
    track_id         SERIAL PRIMARY KEY,
    album_id         INT          NOT NULL,
    track_title      VARCHAR(200) NOT NULL,
    track_duration_s SMALLINT,
    genre            VARCHAR(100),
    FOREIGN KEY (album_id) REFERENCES albums (album_id)
);

-- Data for tests
-- Billie Eilish - LUNCH (track 41) for happy path
INSERT INTO artists (artist_id, artist_name, artist_country)
VALUES (6, 'Billie Eilish', 'US');
INSERT INTO albums (album_id, artist_id, label_id, album_title, album_year)
VALUES (12, 6, 8, 'Hit Me Hard and Soft', 2024);
INSERT INTO tracks (track_id, album_id, track_title, track_duration_s, genre)
VALUES (41, 12, 'LUNCH', 157, 'Alt Pop');

-- Roxy Dekker - Satisfyer (track 7) for "no lyrics" case
INSERT INTO artists (artist_id, artist_name, artist_country)
VALUES (1, 'Roxy Dekker', 'NL');
INSERT INTO albums (album_id, artist_id, label_id, album_title, album_year)
VALUES (1, 1, 1, 'Mama I Made It', 2025);
INSERT INTO tracks (track_id, album_id, track_title, track_duration_s, genre)
VALUES (7, 1, 'Satisfyer', 207, 'Nederpop');

-- Set sequences so future inserts don't collide (if any)
SELECT setval('artists_artist_id_seq', 6);
SELECT setval('albums_album_id_seq', 12);
SELECT setval('tracks_track_id_seq', 41);
