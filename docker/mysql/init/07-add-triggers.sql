-- Add Triggers for Procedural Blossom DB

USE proc_blossom_db;

-- /////
-- USERS
-- /////

DELIMITER $$

CREATE TRIGGER trg_plants_after_insert
AFTER INSERT ON plants
FOR EACH ROW
BEGIN
    IF NEW.user_id IS NOT NULL THEN
        UPDATE users
        SET plants_count = plants_count + 1
        WHERE id = NEW.user_id;
    END IF;
END$$

CREATE TRIGGER trg_plants_after_delete
AFTER DELETE ON plants
FOR EACH ROW
BEGIN
    IF OLD.user_id IS NOT NULL THEN
        UPDATE users
        SET plants_count = GREATEST(plants_count - 1, 0)
        WHERE id = OLD.user_id;
    END IF;
END$$

CREATE TRIGGER trg_plants_after_update
AFTER UPDATE ON plants
FOR EACH ROW
BEGIN -- "<=>" NULL-safe equal
    IF NOT (OLD.user_id <=> NEW.user_id) THEN
        IF OLD.user_id IS NOT NULL THEN
            UPDATE users
            SET plants_count = GREATEST(plants_count - 1, 0)
            WHERE id = OLD.user_id;
        END IF;
        IF NEW.user_id IS NOT NULL THEN
            UPDATE users
            SET plants_count = plants_count + 1
            WHERE id = NEW.user_id;
        END IF;
    END IF;
END$$

-- //////
-- PLANTS
-- //////

CREATE TRIGGER trg_nodes_after_insert
AFTER INSERT ON nodes
FOR EACH ROW
BEGIN
    IF NEW.plant_id IS NOT NULL THEN
        UPDATE plants
        SET nodes_count      = nodes_count + 1,
            nodes_updated_at = CURRENT_TIMESTAMP
        WHERE id = NEW.plant_id;
    END IF;
END$$

CREATE TRIGGER trg_nodes_after_delete
AFTER DELETE ON nodes
FOR EACH ROW
BEGIN
    IF OLD.plant_id IS NOT NULL THEN
        UPDATE plants
        SET nodes_count      = GREATEST(nodes_count - 1, 0),
            nodes_updated_at = CURRENT_TIMESTAMP
        WHERE id = OLD.plant_id;
    END IF;
END$$

CREATE TRIGGER trg_nodes_after_update
AFTER UPDATE ON nodes
FOR EACH ROW
BEGIN -- "<=>" NULL-safe equal
    IF NOT (OLD.plant_id <=> NEW.plant_id) THEN
        IF OLD.plant_id IS NOT NULL THEN
            UPDATE plants
            SET nodes_count      = GREATEST(nodes_count - 1, 0),
                nodes_updated_at = CURRENT_TIMESTAMP
            WHERE id = OLD.plant_id;
        END IF;
        IF NEW.plant_id IS NOT NULL THEN
            UPDATE plants
            SET nodes_count      = nodes_count + 1,
                nodes_updated_at = CURRENT_TIMESTAMP
            WHERE id = NEW.plant_id;
        END IF;
    ELSEIF NEW.plant_id IS NOT NULL THEN
        UPDATE plants
        SET nodes_updated_at = CURRENT_TIMESTAMP
        WHERE id = NEW.plant_id;
    END IF;
END$$

DELIMITER ;
