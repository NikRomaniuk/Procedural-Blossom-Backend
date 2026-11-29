-- Creates users Table for Procedural Blossom DB

USE proc_blossom_db;

CREATE TABLE IF NOT EXISTS users
(
    id              BIGINT          NOT NULL AUTO_INCREMENT,
    name            VARCHAR(255)    NULL,
    email           VARCHAR(254)    NOT NULL,
    password        VARCHAR(255)    NOT NULL,
    plants_count    INT             NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY (email)
);
