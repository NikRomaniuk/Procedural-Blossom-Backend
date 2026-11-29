package io.github.nikromaniuk.proc_blossom.node.persistence;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.plant.PlantEntity;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class NodeEntity
{
    private Long id;

    private NodeType type = NodeType.SEED;

    private Position3 position = Position3.ZERO;

    private Vector3 growthVector = Vector3.ZERO;

    private double radius = 0d;

    private PlantEntity plant;
}
