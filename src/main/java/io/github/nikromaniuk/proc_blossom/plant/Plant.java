package io.github.nikromaniuk.proc_blossom.plant;

import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.user.User;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Plant
{
    private Long id;
    private Vector3 growthVector;
    private double initialGrowthEnergy;
    private User user;

    public Plant(Long id, Vector3 growthVector, double initialGrowthEnergy, User user)
    {
        this.id = id;
        this.growthVector = growthVector != null ? growthVector : Vector3.ZERO;
        this.initialGrowthEnergy = initialGrowthEnergy;
        this.user = user;
    }

    public Plant()
    {
        this.id = null;
        this.growthVector = Vector3.ZERO;
        this.initialGrowthEnergy = 0.0;
        this.user = null;
    }

    public void setGrowthVector(Vector3 growthVector)
    {
        this.growthVector = growthVector != null ? growthVector : Vector3.ZERO;
    }
}
