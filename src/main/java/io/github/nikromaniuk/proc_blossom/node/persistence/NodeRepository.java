package io.github.nikromaniuk.proc_blossom.node.persistence;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.plant.PlantEntity;
import io.github.nikromaniuk.proc_blossom.user.UserEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Types;
import java.util.List;
import java.util.Optional;

@Repository
public class NodeRepository
{
    private static final String SELECT_ALL =
            """
            SELECT n.id,
                   n.type,
                   n.pos_x, n.pos_y, n.pos_z,
                   n.vec_x, n.vec_y, n.vec_z,
                   n.radius,
                   p.id AS plant_id,
                   p.vec_x AS plant_vec_x,
                   p.vec_y AS plant_vec_y,
                   p.vec_z AS plant_vec_z,
                   p.initial_growth_energy AS plant_initial_growth_energy,
                   p.user_id AS plant_user_id,
                   u.name AS user_name,
                   u.email AS user_email,
                   u.password AS user_password
            FROM nodes n
            LEFT JOIN plants p ON p.id = n.plant_id
            LEFT JOIN users u ON u.id = p.user_id
            """;

    private static final String SELECT_BY_ID =
            """
            SELECT n.id,
                   n.type,
                   n.pos_x, n.pos_y, n.pos_z,
                   n.vec_x, n.vec_y, n.vec_z,
                   n.radius,
                   p.id AS plant_id,
                   p.vec_x AS plant_vec_x,
                   p.vec_y AS plant_vec_y,
                   p.vec_z AS plant_vec_z,
                   p.initial_growth_energy AS plant_initial_growth_energy,
                   p.user_id AS plant_user_id,
                   u.name AS user_name,
                   u.email AS user_email,
                   u.password AS user_password
            FROM nodes n
            LEFT JOIN plants p ON p.id = n.plant_id
            LEFT JOIN users u ON u.id = p.user_id
            WHERE n.id = ?
            """;

    private static final String INSERT =
            """
            INSERT INTO nodes (type, pos_x, pos_y, pos_z, vec_x, vec_y, vec_z, radius, plant_id)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

    private static final String UPDATE =
            """
            UPDATE nodes
            SET type = ?,
                pos_x = ?, pos_y = ?, pos_z = ?,
                vec_x = ?, vec_y = ?, vec_z = ?,
                radius = ?, plant_id = ?
            WHERE id = ?
            """;

    private static final RowMapper<NodeEntity> NODE_ROW_MAPPER = (rs, rowNum) ->
    {
        NodeEntity entity = new NodeEntity();
        entity.setId(rs.getLong("id"));
        entity.setType(NodeType.valueOf(rs.getString("type")));
        entity.setPosition(Position3.of(
                rs.getDouble("pos_x"),
                rs.getDouble("pos_y"),
                rs.getDouble("pos_z")));
        entity.setGrowthVector(Vector3.of(
                rs.getDouble("vec_x"),
                rs.getDouble("vec_y"),
                rs.getDouble("vec_z")));
        entity.setRadius(rs.getDouble("radius"));

        Long plantId = rs.getObject("plant_id", Long.class);
        if (plantId != null)
        {
            PlantEntity plant = new PlantEntity();
            plant.setId(plantId);
            plant.setGrowthVector(Vector3.of(
                    rs.getDouble("plant_vec_x"),
                    rs.getDouble("plant_vec_y"),
                    rs.getDouble("plant_vec_z")));
            plant.setInitialGrowthEnergy(rs.getDouble("plant_initial_growth_energy"));

            Long userId = rs.getObject("plant_user_id", Long.class);
            if (userId != null)
            {
                UserEntity user = new UserEntity();
                user.setId(userId);
                user.setName(rs.getString("user_name"));
                user.setEmail(rs.getString("user_email"));
                user.setPassword(rs.getString("user_password"));
                plant.setUser(user);
            }

            entity.setPlant(plant);
        }

        return entity;
    };

    private final JdbcTemplate jdbcTemplate;

    public NodeRepository(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<NodeEntity> findAll()
    {
        return jdbcTemplate.query(SELECT_ALL, NODE_ROW_MAPPER);
    }

    public Optional<NodeEntity> findById(Long id)
    {
        return jdbcTemplate.query(SELECT_BY_ID, NODE_ROW_MAPPER, id).stream().findFirst();
    }

    public NodeEntity save(NodeEntity entity)
    {
        Position3 position = entity.getPosition();
        Vector3 growthVector = entity.getGrowthVector();
        Long plantId = entity.getPlant() != null ? entity.getPlant().getId() : null;

        if (entity.getId() == null)
        {
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection ->
            {
                PreparedStatement statement = connection.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS);
                statement.setString(1, entity.getType().name());
                statement.setDouble(2, position.x());
                statement.setDouble(3, position.y());
                statement.setDouble(4, position.z());
                statement.setDouble(5, growthVector.x());
                statement.setDouble(6, growthVector.y());
                statement.setDouble(7, growthVector.z());
                statement.setDouble(8, entity.getRadius());
                statement.setObject(9, plantId, Types.BIGINT);
                return statement;
            }, keyHolder);

            Number generatedId = keyHolder.getKey();
            if (generatedId != null)
            {
                entity.setId(generatedId.longValue());
            }
        }
        else
        {
            jdbcTemplate.update(UPDATE, statement ->
            {
                statement.setString(1, entity.getType().name());
                statement.setDouble(2, position.x());
                statement.setDouble(3, position.y());
                statement.setDouble(4, position.z());
                statement.setDouble(5, growthVector.x());
                statement.setDouble(6, growthVector.y());
                statement.setDouble(7, growthVector.z());
                statement.setDouble(8, entity.getRadius());
                statement.setObject(9, plantId, Types.BIGINT);
                statement.setLong(10, entity.getId());
            });
        }

        return entity;
    }
}
