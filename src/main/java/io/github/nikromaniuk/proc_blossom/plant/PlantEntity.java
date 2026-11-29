package io.github.nikromaniuk.proc_blossom.plant;

import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.user.UserEntity;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PlantEntity
{
    private Long id;

    private Vector3 growthVector = Vector3.ZERO;

    private double initialGrowthEnergy = 0d;

    private UserEntity user;
}
