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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    @Column(name = "growth_vector", nullable = false)
    private Vector3 growthVector = Vector3.ZERO;

    @Column(name = "initial_growth_energy", nullable = false)
    private double initialGrowthEnergy = 0d;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
