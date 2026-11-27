package io.github.nikromaniuk.proc_blossom.node.domain;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public abstract class AbstractNode
{
    private Long id;
    private Position3 position;
    private Vector3 growthVector;
    private double radius;

    public AbstractNode(Long id,
                        Position3 position,
                        Vector3 growthVector,
                        double radius)
    {
        this.id = id;
        this.position = position;
        this.growthVector = growthVector;
        this.radius = radius;
    }
}
