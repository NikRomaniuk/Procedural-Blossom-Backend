package io.github.nikromaniuk.proc_blossom.link;

import io.github.nikromaniuk.proc_blossom.node.domain.AbstractNode;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Link
{
    private Long id;
    private AbstractNode connectedTo;
    private AbstractNode connectedFrom;

    public Link(Long id, AbstractNode connectedTo, AbstractNode connectedFrom)
    {
        this.id = id;
        this.connectedTo = connectedTo;
        this.connectedFrom = connectedFrom;
    }
}
