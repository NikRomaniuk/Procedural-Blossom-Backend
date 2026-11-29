package io.github.nikromaniuk.proc_blossom.plant;

import io.github.nikromaniuk.proc_blossom.plant.dto.PlantCreateDto;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantRandomCreateDto;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantRandomResponseDto;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plant")
public class PlantController
{
    private final PlantService service;

    public PlantController(PlantService plantService)
    {
        this.service = plantService;
    }

    @GetMapping
    public List<PlantResponseDto> getAllPlants()
    {
        return service.getAllPlants();
    }

    @PostMapping("/create")
    public ResponseEntity<String> createPlant(@Valid @RequestBody PlantCreateDto request)
    {
        service.createPlant(request);

        return ResponseEntity.status(HttpStatus.CREATED).body("Plant created successfully");
    }

    @PostMapping("/create/random")
    public ResponseEntity<String> createPlantRandom(@Valid @RequestBody PlantRandomCreateDto request)
    {
        PlantRandomResponseDto result = service.createPlantRandom(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(result.toSummaryMessage());
    }
}
