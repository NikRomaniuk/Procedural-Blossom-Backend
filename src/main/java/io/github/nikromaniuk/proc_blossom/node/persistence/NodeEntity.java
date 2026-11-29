package io.github.nikromaniuk.proc_blossom.node.persistence;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.plant.PlantEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "nodes")
@Getter @Setter
public class NodeEntity
{
    @Id
    private Long id;

    @Enumerated(EnumType.STRING)
    private NodeType type = NodeType.SEED;

    @Embedded
    private Position3 position = Position3.ZERO;

    @Embedded
    private Vector3 growthVector = Vector3.ZERO;

    private double radius = 0d;

    @ManyToOne
    @JoinColumn(name = "plant_id")
    private PlantEntity plant;
}
