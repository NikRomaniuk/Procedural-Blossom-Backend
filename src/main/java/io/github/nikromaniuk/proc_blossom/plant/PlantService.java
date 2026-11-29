package io.github.nikromaniuk.proc_blossom.plant;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.link.LinkEntity;
import io.github.nikromaniuk.proc_blossom.link.LinkService;
import io.github.nikromaniuk.proc_blossom.link.dto.LinkCreateDto;
import io.github.nikromaniuk.proc_blossom.node.NodeService;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeCreateDto;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantCreateDto;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantRandomCreateDto;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantRandomResponseDto;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantResponseDto;
import io.github.nikromaniuk.proc_blossom.plant.mappers.PlantPersistenceMapper;
import io.github.nikromaniuk.proc_blossom.plant.mappers.PlantWebMapper;
import io.github.nikromaniuk.proc_blossom.user.User;
import io.github.nikromaniuk.proc_blossom.user.UserService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;

@Service
@Transactional(readOnly = true)
public class PlantService
{
    private static final RandomGeneratorFactory<RandomGenerator> RANDOM_FACTORY =
            RandomGeneratorFactory.of("L64X128MixRandom");
    private static final double COST_PER_NODE = 2.0;
    private static final double COST_PER_CONTROL_POINT = 0.25;

    private final PlantRepository plantRepository;
    private final PlantWebMapper plantWebMapper;
    private final PlantPersistenceMapper plantPersistenceMapper;
    private final UserService userService;
    private final NodeService nodeService;
    private final LinkService linkService;

    public PlantService(
            PlantRepository plantRepository,
            PlantWebMapper plantWebMapper,
            PlantPersistenceMapper plantPersistenceMapper,
            UserService userService,
            NodeService nodeService,
            LinkService linkService
    ) {
        this.plantRepository = plantRepository;
        this.plantWebMapper = plantWebMapper;
        this.plantPersistenceMapper = plantPersistenceMapper;
        this.userService = userService;
        this.nodeService = nodeService;
        this.linkService = linkService;
    }

    public List<PlantResponseDto> getAllPlants()
    {
        return plantRepository.findAll().stream()
                .map(plantPersistenceMapper::toDomain)
                .map(plantWebMapper::toResponse)
                .toList();
    }

    @Transactional
    public void createPlant(PlantCreateDto createDto)
    {
        if (createDto == null)
        {
            throw new IllegalArgumentException("Create DTO must not be null");
        }

        User user = userService.getUserById(createDto.userId());

        Plant plant = plantWebMapper.toDomain(createDto);
        plant.setUser(user);

        PlantEntity plantEntity = plantPersistenceMapper.toNewEntity(plant);

        plantRepository.save(plantEntity);
    }

    @Transactional
    public PlantRandomResponseDto createPlantRandom(PlantRandomCreateDto createDto)
    {
        if (createDto == null)
        {
            throw new IllegalArgumentException("Create DTO must not be null");
        }

        User user = userService.getUserById(createDto.userId());

        long seed = (createDto.seed() != null) ? createDto.seed()
                    : ThreadLocalRandom.current().nextLong();

        int plantsCreated = 0;
        int nodesCreated = 0;
        int linksCreated = 0;

        RandomGenerator random = RANDOM_FACTORY.create(seed);

        for (int i = 0; i < createDto.amount(); i++)
        {
            Plant plant = new Plant();
            plant.setGrowthVector(Vector3.of(
                    random.nextDouble(-1.0, 1.0),
                    random.nextDouble(2.0),
                    random.nextDouble(-1.0, 1.0))
                    .normalize());
            plant.setInitialGrowthEnergy(random.nextDouble(COST_PER_NODE,20.0));
            plant.setUser(user);

            PlantEntity plantEntity = plantRepository.save(
                    plantPersistenceMapper.toNewEntity(plant));
            plantsCreated++;

            List<NodeEntity> nodeEntities = new ArrayList<>();
            List<LinkEntity> linkEntities = new ArrayList<>();

            int nodesAmount = (int) (plant.getInitialGrowthEnergy() / COST_PER_NODE);
            Position3 prevPosition = Position3.ZERO;
            Vector3 prevVector = plantEntity.getGrowthVector();

            for (int j = 0; j < nodesAmount; j++)
            {
                NodeType type = NodeType.REGULAR;

                if (j == 0 && j == (nodesAmount - 1)) { type = NodeType.SEED; }
                else if (j == (nodesAmount - 1))
                {
                    if (random.nextInt(2) == 0) { type = NodeType.FLOWER; }
                    else { type = NodeType.FRUIT; }
                }

                Position3 position = prevPosition;

                if (j != 0)
                {
                    double growthStrength = random.nextDouble(1.0, 3.0);
                    Position3 delta = Position3.of(prevVector.x(),  prevVector.y(), prevVector.z());
                    delta.scale(growthStrength);

                    position = prevPosition.add(delta);
                    prevPosition = position;
                }

                Vector3 vector = Vector3.of(
                        random.nextDouble(-1.0, 1.0),
                        random.nextDouble(-1.0, 1.0),
                        random.nextDouble(-1.0, 1.0))
                        .normalize();

                vector.add(plantEntity.getGrowthVector());
                vector.normalize();
                prevVector = vector;

                NodeCreateDto nodeCreateDto = new NodeCreateDto(
                        plantEntity.getId(),
                        type, position, vector,
                        random.nextDouble(1.0, 10.0));

                nodeEntities.add(nodeService.createNode(nodeCreateDto));
                nodesCreated++;
            }

            if (nodeEntities.size() > 1)
            {
                for (int j = 0; j < nodeEntities.size() - 1; j++)
                {
                    NodeEntity fromNode = nodeEntities.get(j);
                    NodeEntity toNode = nodeEntities.get(j + 1);
                    int controlPointsAmount = (int)
                            (fromNode.getPosition().distanceTo(toNode.getPosition()) / COST_PER_CONTROL_POINT);

                    LinkCreateDto linkCreateDto = new LinkCreateDto(
                            fromNode.getId(),
                            toNode.getId(),
                            controlPointsAmount
                    );

                    linkEntities.add(linkService.createLink(linkCreateDto));
                    linksCreated++;
                }
            }
        }

        return new PlantRandomResponseDto(seed, plantsCreated, nodesCreated, linksCreated);
    }

    public Plant getPlantById(Long id)
    {
        PlantEntity plantEntity = plantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requested Plant not found"));

        return plantPersistenceMapper.toDomain(plantEntity);
    }
}
