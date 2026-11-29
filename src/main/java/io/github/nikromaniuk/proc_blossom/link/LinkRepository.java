package io.github.nikromaniuk.proc_blossom.link;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import io.github.nikromaniuk.proc_blossom.plant.PlantEntity;
import io.github.nikromaniuk.proc_blossom.user.UserEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.List;
import java.util.Optional;

@Repository
public class LinkRepository
{
    private static final String SELECT_ALL =
            """
            SELECT l.id,
                   l.control_point_count,
                   l.connected_from_id      AS from_id,
                   nf.type                  AS from_type,
                   nf.pos_x                 AS from_pos_x,
                   nf.pos_y                 AS from_pos_y,
                   nf.pos_z                 AS from_pos_z,
                   nf.vec_x                 AS from_vec_x,
                   nf.vec_y                 AS from_vec_y,
                   nf.vec_z                 AS from_vec_z,
                   nf.radius                AS from_radius,
                   pf.id                    AS from_plant_id,
                   pf.vec_x                 AS from_plant_vec_x,
                   pf.vec_y                 AS from_plant_vec_y,
                   pf.vec_z                 AS from_plant_vec_z,
                   pf.initial_growth_energy AS from_plant_initial_growth_energy,
                   pf.user_id               AS from_plant_user_id,
                   uf.name                  AS from_user_name,
                   uf.email                 AS from_user_email,
                   uf.password              AS from_user_password,
                   l.connected_to_id        AS to_id,
                   nt.type                  AS to_type,
                   nt.pos_x                 AS to_pos_x,
                   nt.pos_y                 AS to_pos_y,
                   nt.pos_z                 AS to_pos_z,
                   nt.vec_x                 AS to_vec_x,
                   nt.vec_y                 AS to_vec_y,
                   nt.vec_z                 AS to_vec_z,
                   nt.radius                AS to_radius,
                   pt.id                    AS to_plant_id,
                   pt.vec_x                 AS to_plant_vec_x,
                   pt.vec_y                 AS to_plant_vec_y,
                   pt.vec_z                 AS to_plant_vec_z,
                   pt.initial_growth_energy AS to_plant_initial_growth_energy,
                   pt.user_id               AS to_plant_user_id,
                   ut.name                  AS to_user_name,
                   ut.email                 AS to_user_email,
                   ut.password              AS to_user_password
            FROM links l
                     LEFT JOIN nodes nf ON nf.id = l.connected_from_id
                     LEFT JOIN plants pf ON pf.id = nf.plant_id
                     LEFT JOIN users uf ON uf.id = pf.user_id
                     LEFT JOIN nodes nt ON nt.id = l.connected_to_id
                     LEFT JOIN plants pt ON pt.id = nt.plant_id
                     LEFT JOIN users ut ON ut.id = pt.user_id
            """;

    private static final String SELECT_BY_ID = SELECT_ALL + " WHERE l.id = ?";

    private static final String INSERT =
            """
            INSERT INTO links (connected_to_id, connected_from_id, control_point_count)
            VALUES (?, ?, ?)
            """;

    private static final String UPDATE =
            """
            UPDATE links
            SET connected_to_id = ?, connected_from_id = ?, control_point_count = ?
            WHERE id = ?
            """;

    private static final RowMapper<LinkEntity> LINK_ROW_MAPPER = (rs, rowNum) ->
    {
        LinkEntity entity = new LinkEntity();
        entity.setId(rs.getLong("id"));
        entity.setControlPointCount(rs.getInt("control_point_count"));
        entity.setConnectedFrom(mapNode(rs, "from_"));
        entity.setConnectedTo(mapNode(rs, "to_"));
        return entity;
    };

    private static NodeEntity mapNode(ResultSet rs, String prefix) throws SQLException
    {
        Long nodeId = rs.getObject(prefix + "id", Long.class);
        if (nodeId == null)
        {
            return null;
        }

        NodeEntity node = new NodeEntity();
        node.setId(nodeId);
        node.setType(NodeType.valueOf(rs.getString(prefix + "type")));
        node.setPosition(Position3.of(
                rs.getDouble(prefix + "pos_x"),
                rs.getDouble(prefix + "pos_y"),
                rs.getDouble(prefix + "pos_z")));
        node.setGrowthVector(Vector3.of(
                rs.getDouble(prefix + "vec_x"),
                rs.getDouble(prefix + "vec_y"),
                rs.getDouble(prefix + "vec_z")));
        node.setRadius(rs.getDouble(prefix + "radius"));

        Long plantId = rs.getObject(prefix + "plant_id", Long.class);
        if (plantId != null)
        {
            PlantEntity plant = new PlantEntity();
            plant.setId(plantId);
            plant.setGrowthVector(Vector3.of(
                    rs.getDouble(prefix + "plant_vec_x"),
                    rs.getDouble(prefix + "plant_vec_y"),
                    rs.getDouble(prefix + "plant_vec_z")));
            plant.setInitialGrowthEnergy(rs.getDouble(prefix + "plant_initial_growth_energy"));

            Long userId = rs.getObject(prefix + "plant_user_id", Long.class);
            if (userId != null)
            {
                UserEntity user = new UserEntity();
                user.setId(userId);
                user.setName(rs.getString(prefix + "user_name"));
                user.setEmail(rs.getString(prefix + "user_email"));
                user.setPassword(rs.getString(prefix + "user_password"));
                plant.setUser(user);
            }

            node.setPlant(plant);
        }

        return node;
    }

    private final JdbcTemplate jdbcTemplate;

    public LinkRepository(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<LinkEntity> findAll()
    {
        return jdbcTemplate.query(SELECT_ALL, LINK_ROW_MAPPER);
    }

    public Optional<LinkEntity> findById(Long id)
    {
        return jdbcTemplate.query(SELECT_BY_ID, LINK_ROW_MAPPER, id).stream().findFirst();
    }

    public LinkEntity save(LinkEntity entity)
    {
        Long connectedToId = entity.getConnectedTo() != null ? entity.getConnectedTo().getId() : null;
        Long connectedFromId = entity.getConnectedFrom() != null ? entity.getConnectedFrom().getId() : null;

        if (entity.getId() == null)
        {
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection ->
            {
                PreparedStatement statement = connection.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS);
                statement.setObject(1, connectedToId, Types.BIGINT);
                statement.setObject(2, connectedFromId, Types.BIGINT);
                statement.setInt(3, entity.getControlPointCount());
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
                statement.setObject(1, connectedToId, Types.BIGINT);
                statement.setObject(2, connectedFromId, Types.BIGINT);
                statement.setInt(3, entity.getControlPointCount());
                statement.setLong(4, entity.getId());
            });
        }

        return entity;
    }
}
