package io.github.nikromaniuk.proc_blossom.node.domain;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.plant.Plant;

public class RegularNode extends AbstractNode
{
    public RegularNode(Long id,
                       Position3 position,
                       Vector3 growthVector,
                       double radius,
                       Plant plant)
    {
        super(id, position, growthVector, radius, plant);
    }
}
