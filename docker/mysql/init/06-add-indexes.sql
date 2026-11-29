-- Add Indexes for Procedural Blossom DB

USE proc_blossom_db;

-- Users Table Indexes
ALTER TABLE users ADD INDEX idx_users_plants_count(plants_count);

-- Plants Table Indexes
ALTER TABLE plants ADD INDEX idx_plants_nodes_count(nodes_count);
ALTER TABLE plants ADD INDEX idx_plants_nodes_updated_at(nodes_updated_at);
