-- Add Functions for Procedural Blossom DB

USE proc_blossom_db;

-- Checks if one Node is directly linked to another Node
-- Returns TRUE when a direct Link exists between the two Nodes
-- Returns FALSE otherwise

DELIMITER $$

CREATE FUNCTION fn_are_nodes_linked(node_1 BIGINT, node_2 BIGINT)
RETURNS BOOLEAN
DETERMINISTIC
BEGIN
    DECLARE v_plant_1 BIGINT DEFAULT NULL;
    DECLARE v_plant_2 BIGINT DEFAULT NULL;

    IF node_1 IS NULL OR node_2 IS NULL OR node_1 = node_2 THEN
        RETURN FALSE;
    END IF;

    SET v_plant_1 = (SELECT plant_id FROM nodes WHERE id = node_1);
    SET v_plant_2 = (SELECT plant_id FROM nodes WHERE id = node_2);

    IF v_plant_1 IS NULL OR v_plant_2 IS NULL OR v_plant_1 <> v_plant_2 THEN
        RETURN FALSE;
    END IF;

    RETURN EXISTS
    (
        SELECT 1
        FROM links
        WHERE (connected_from_id = node_1 AND connected_to_id = node_2)
           OR (connected_from_id = node_2 AND connected_to_id = node_1)
    );
END$$

DELIMITER ;
