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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private NodeType type =  NodeType.SEED;

    @Embedded
    @Column(name = "position", nullable = false)
    private Position3 position = Position3.ZERO;

    @Embedded
    @Column(name = "growth_vector", nullable = false)
    private Vector3 growthVector = Vector3.ZERO;

    @Column(name = "radius", nullable = false)
    private double radius = 0d;

    @ManyToOne
    @JoinColumn(name = "plant_id")
    private PlantEntity plant;
}
