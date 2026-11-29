-- Creates nodes Table for Procedural Blossom DB

USE proc_blossom_db;

CREATE TABLE IF NOT EXISTS nodes
(
    id          BIGINT          NOT NULL AUTO_INCREMENT,
    type        VARCHAR(255)    NOT NULL,
    pos_x       DOUBLE          NOT NULL,
    pos_y       DOUBLE          NOT NULL,
    pos_z       DOUBLE          NOT NULL,
    vec_x       DOUBLE          NOT NULL,
    vec_y       DOUBLE          NOT NULL,
    vec_z       DOUBLE          NOT NULL,
    radius      DOUBLE          NOT NULL,
    plant_id    BIGINT          NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_nodes_plant FOREIGN KEY (plant_id) REFERENCES plants (id)
);
