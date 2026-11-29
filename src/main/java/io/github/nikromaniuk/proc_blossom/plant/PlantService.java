package io.github.nikromaniuk.proc_blossom.plant;

import io.github.nikromaniuk.proc_blossom.plant.dto.PlantCreateDto;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantResponseDto;
import io.github.nikromaniuk.proc_blossom.plant.mappers.PlantPersistenceMapper;
import io.github.nikromaniuk.proc_blossom.plant.mappers.PlantWebMapper;
import io.github.nikromaniuk.proc_blossom.user.User;
import io.github.nikromaniuk.proc_blossom.user.UserService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class PlantService
{
    private final PlantRepository plantRepository;
    private final PlantWebMapper plantWebMapper;
    private final PlantPersistenceMapper plantPersistenceMapper;
    private final UserService userService;

    public PlantService(
            PlantRepository plantRepository,
            PlantWebMapper plantWebMapper,
            PlantPersistenceMapper plantPersistenceMapper,
            UserService userService
    ) {
        this.plantRepository = plantRepository;
        this.plantWebMapper = plantWebMapper;
        this.plantPersistenceMapper = plantPersistenceMapper;
        this.userService = userService;
    }

    public List<PlantResponseDto> getAllPlants()
    {
        return plantRepository.findAll().stream()
                .map(plantPersistenceMapper::toDomain)
                .map(plantWebMapper::toResponse)
                .toList();
    }

    @Transactional
    public void createPlant(PlantCreateDto dto)
    {
        if (dto == null)
        {
            throw new IllegalArgumentException("PlantCreateDto must not be null");
        }

        User user = userService.getUserById(dto.userId());

        Plant plant = plantWebMapper.toDomain(dto);
        plant.setUser(user);

        PlantEntity plantEntity = plantPersistenceMapper.toNewEntity(plant);

        plantRepository.save(plantEntity);
    }

    public Plant getPlantById(Long id)
    {
        PlantEntity plantEntity = plantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requested Plant not found"));

        return plantPersistenceMapper.toDomain(plantEntity);
    }
}
