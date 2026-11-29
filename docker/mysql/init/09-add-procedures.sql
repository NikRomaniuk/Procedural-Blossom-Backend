-- Add Procedures for Procedural Blossom DB

USE proc_blossom_db;

-- Creates a Link between two Nodes

DELIMITER $$

CREATE PROCEDURE sp_link_nodes(IN p_node_1 BIGINT,
                               IN p_node_2 BIGINT,
                               OUT link_id BIGINT)
BEGIN
    DECLARE v_id_1 BIGINT DEFAULT NULL;
    DECLARE v_id_2 BIGINT DEFAULT NULL;
    DECLARE v_plant_1 BIGINT DEFAULT NULL;
    DECLARE v_plant_2 BIGINT DEFAULT NULL;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    SET link_id = NULL;

    IF p_node_1 IS NULL OR p_node_2 IS NULL THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Both Node IDs must be provided';
    END IF;

    IF p_node_1 = p_node_2 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Node cannot be linked to itself';
    END IF;

    START TRANSACTION;

    IF p_node_1 < p_node_2 THEN
        SELECT id, plant_id INTO v_id_1, v_plant_1 FROM nodes WHERE id = p_node_1 FOR UPDATE;
        SELECT id, plant_id INTO v_id_2, v_plant_2 FROM nodes WHERE id = p_node_2 FOR UPDATE;
    ELSE
        SELECT id, plant_id INTO v_id_2, v_plant_2 FROM nodes WHERE id = p_node_2 FOR UPDATE;
        SELECT id, plant_id INTO v_id_1, v_plant_1 FROM nodes WHERE id = p_node_1 FOR UPDATE;
    END IF;

    IF v_id_1 IS NULL THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'First Node does not exist';
    END IF;

    IF v_id_2 IS NULL THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Second Node does not exist';
    END IF;

    IF v_plant_1 IS NULL OR v_plant_2 IS NULL THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Both nodes must belong to a Plant';
    END IF;

    IF v_plant_1 <> v_plant_2 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Nodes must belong to the same Plant';
    END IF;

    SET link_id = (SELECT id
                   FROM links
                   WHERE (connected_from_id = p_node_1 AND connected_to_id = p_node_2)
                      OR (connected_from_id = p_node_2 AND connected_to_id = p_node_1)
                   LIMIT 1);

    IF link_id IS NULL THEN
        INSERT INTO links (connected_from_id, connected_to_id)
        VALUES (p_node_1, p_node_2);

        SET link_id = LAST_INSERT_ID();
    END IF;

    COMMIT;
END$$

DELIMITER ;
