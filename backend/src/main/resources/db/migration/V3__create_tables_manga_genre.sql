-- alinha o id de users com o Long da entidade
ALTER TABLE users ALTER COLUMN id TYPE bigint;
ALTER SEQUENCE users_id_seq AS bigint;

CREATE TABLE genres (
                        id   bigserial PRIMARY KEY,
                        name varchar(255) NOT NULL UNIQUE
);

CREATE TABLE mangas (
                        id                 bigserial PRIMARY KEY,
                        user_id            bigint       NOT NULL REFERENCES users (id) ON DELETE CASCADE,
                        mal_id             bigint,
                        title              varchar(255) NOT NULL,
                        author             varchar(255),
                        release_year       integer,
                        cover_url          varchar(500),
                        type               varchar(255),
                        publication_status varchar(255),
                        reading_status     varchar(255),
                        total_chapters     integer,
                        last_chapter_read  numeric(38, 2),
                        rating             integer CHECK (rating BETWEEN 0 AND 10),
                        notes              text,
                        last_read_at       timestamp(6),
                        created_at         timestamp(6),
                        CONSTRAINT uk_mangas_user_mal UNIQUE (user_id, mal_id)
);

CREATE TABLE manga_genres (
                              manga_id bigint NOT NULL REFERENCES mangas (id) ON DELETE CASCADE,
                              genre_id bigint NOT NULL REFERENCES genres (id),
                              PRIMARY KEY (manga_id, genre_id)
);