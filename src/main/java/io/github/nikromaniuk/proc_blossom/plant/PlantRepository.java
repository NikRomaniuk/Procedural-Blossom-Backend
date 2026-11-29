package io.github.nikromaniuk.proc_blossom.plant;

import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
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
public class PlantRepository
{
    private static final String SELECT_ALL =
            """
            SELECT p.id,
                   p.vec_x, p.vec_y, p.vec_z,
                   p.initial_growth_energy,
                   u.id AS user_id,
                   u.name AS user_name,
                   u.email AS user_email,
                   u.password AS user_password
            FROM plants p
            LEFT JOIN users u ON u.id = p.user_id
            """;

    private static final String SELECT_BY_ID =
            """
            SELECT p.id,
                   p.vec_x, p.vec_y, p.vec_z,
                   p.initial_growth_energy,
                   u.id AS user_id,
                   u.name AS user_name,
                   u.email AS user_email,
                   u.password AS user_password
            FROM plants p
            LEFT JOIN users u ON u.id = p.user_id
            WHERE p.id = ?
            """;

    private static final String INSERT =
            """
            INSERT INTO plants (vec_x, vec_y, vec_z, initial_growth_energy, user_id)
            VALUES (?, ?, ?, ?, ?)
            """;

    private static final String UPDATE =
            """
            UPDATE plants
            SET vec_x = ?, vec_y = ?, vec_z = ?, initial_growth_energy = ?, user_id = ?
            WHERE id = ?
            """;

    private static final RowMapper<PlantEntity> PLANT_ROW_MAPPER = (rs, rowNum) ->
    {
        PlantEntity entity = new PlantEntity();
        entity.setId(rs.getLong("id"));
        entity.setGrowthVector(Vector3.of(
                rs.getDouble("vec_x"),
                rs.getDouble("vec_y"),
                rs.getDouble("vec_z")));
        entity.setInitialGrowthEnergy(rs.getDouble("initial_growth_energy"));

        Long userId = rs.getObject("user_id", Long.class);
        if (userId != null)
        {
            UserEntity user = new UserEntity();
            user.setId(userId);
            user.setName(rs.getString("user_name"));
            user.setEmail(rs.getString("user_email"));
            user.setPassword(rs.getString("user_password"));
            entity.setUser(user);
        }

        return entity;
    };

    private final JdbcTemplate jdbcTemplate;

    public PlantRepository(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<PlantEntity> findAll()
    {
        return jdbcTemplate.query(SELECT_ALL, PLANT_ROW_MAPPER);
    }

    public Optional<PlantEntity> findById(Long id)
    {
        return jdbcTemplate.query(SELECT_BY_ID, PLANT_ROW_MAPPER, id).stream().findFirst();
    }

    public PlantEntity save(PlantEntity entity)
    {
        Vector3 growthVector = entity.getGrowthVector();
        Long userId = entity.getUser() != null ? entity.getUser().getId() : null;

        if (entity.getId() == null)
        {
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection ->
            {
                PreparedStatement statement = connection.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS);
                statement.setDouble(1, growthVector.x());
                statement.setDouble(2, growthVector.y());
                statement.setDouble(3, growthVector.z());
                statement.setDouble(4, entity.getInitialGrowthEnergy());
                statement.setObject(5, userId, Types.BIGINT);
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
                statement.setDouble(1, growthVector.x());
                statement.setDouble(2, growthVector.y());
                statement.setDouble(3, growthVector.z());
                statement.setDouble(4, entity.getInitialGrowthEnergy());
                statement.setObject(5, userId, Types.BIGINT);
                statement.setLong(6, entity.getId());
            });
        }

        return entity;
    }
}
