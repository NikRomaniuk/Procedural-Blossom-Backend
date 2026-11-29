package io.github.nikromaniuk.proc_blossom.plant;

import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.user.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "plants")
@Getter @Setter
public class PlantEntity
{
    @Id
    private Long id;

    @Embedded
    private Vector3 growthVector = Vector3.ZERO;

    private double initialGrowthEnergy = 0d;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
