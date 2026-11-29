-- Creates Database for Procedural Blossom
--
-- IF RUNNING WITH BACKEND:
-- The name must match MYSQL_DATABASE in .env / compose.yaml (default: proc_blossom_db)
SET default_storage_engine = InnoDB;

CREATE DATABASE IF NOT EXISTS 'proc_blossom_db'
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
