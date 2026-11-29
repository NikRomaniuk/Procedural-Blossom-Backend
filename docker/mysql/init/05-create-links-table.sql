-- Creates links Table for Procedural Blossom DB

USE proc_blossom_db;

CREATE TABLE IF NOT EXISTS links
(
    id                      BIGINT  NOT NULL AUTO_INCREMENT,
    connected_to_id         BIGINT  NULL,
    connected_from_id       BIGINT  NULL,
    control_point_count     INT     NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    CONSTRAINT fk_links_connected_to   FOREIGN KEY (connected_to_id)   REFERENCES nodes (id),
    CONSTRAINT fk_links_connected_from FOREIGN KEY (connected_from_id) REFERENCES nodes (id)
);
