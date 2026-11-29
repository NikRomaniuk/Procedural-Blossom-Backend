-- Creates plants Table for Procedural Blossom DB

USE proc_blossom_db;

CREATE TABLE IF NOT EXISTS plants
(
    id                      BIGINT      NOT NULL AUTO_INCREMENT,
    vec_x                   DOUBLE      NOT NULL,
    vec_y                   DOUBLE      NOT NULL,
    vec_z                   DOUBLE      NOT NULL,
    initial_growth_energy   DOUBLE      NOT NULL,
    nodes_count             INT         NOT NULL DEFAULT 0,
    nodes_updated_at        TIMESTAMP   NULL,
    user_id                 BIGINT      NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_plants_user FOREIGN KEY (user_id) REFERENCES users (id)
);
