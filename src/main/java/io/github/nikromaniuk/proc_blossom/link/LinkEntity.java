package io.github.nikromaniuk.proc_blossom.link;

import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "links")
@Getter @Setter
public class LinkEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "connected_to_id")
    private NodeEntity connectedTo;

    @ManyToOne
    @JoinColumn(name = "connected_from_id")
    private NodeEntity connectedFrom;
}
