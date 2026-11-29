package io.github.nikromaniuk.proc_blossom.link;

import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LinkEntity
{
    private Long id;

    private NodeEntity connectedTo;

    private NodeEntity connectedFrom;

    @PositiveOrZero
    private int controlPointCount = 0;
}
