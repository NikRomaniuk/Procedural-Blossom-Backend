package io.github.nikromaniuk.proc_blossom.user;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository
{
    private static final String SELECT_ALL =
            """
            SELECT id, name, email, password FROM users
            """;

    private static final String SELECT_BY_ID =
            """
            SELECT id, name, email, password FROM users WHERE id = ?
            """;

    private static final String SELECT_BY_EMAIL =
            """
            SELECT id, name, email, password FROM users WHERE email = ?
            """;

    private static final String INSERT =
            """
            INSERT INTO users (name, email, password) VALUES (?, ?, ?)
            """;

    private static final String UPDATE =
            """
            UPDATE users SET name = ?, email = ?, password = ? WHERE id = ?
            """;

    private static final RowMapper<UserEntity> USER_ROW_MAPPER = (rs, rowNum) ->
    {
        UserEntity entity = new UserEntity();
        entity.setId(rs.getLong("id"));
        entity.setName(rs.getString("name"));
        entity.setEmail(rs.getString("email"));
        entity.setPassword(rs.getString("password"));
        return entity;
    };

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<UserEntity> findAll()
    {
        return jdbcTemplate.query(SELECT_ALL, USER_ROW_MAPPER);
    }

    public Optional<UserEntity> findById(Long id)
    {
        return jdbcTemplate.query(SELECT_BY_ID, USER_ROW_MAPPER, id).stream().findFirst();
    }

    public Optional<UserEntity> findByEmail(String email)
    {
        return jdbcTemplate.query(SELECT_BY_EMAIL, USER_ROW_MAPPER, email).stream().findFirst();
    }

    public UserEntity save(UserEntity entity)
    {
        if (entity.getId() == null)
        {
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection ->
            {
                PreparedStatement statement = connection.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS);
                statement.setString(1, entity.getName());
                statement.setString(2, entity.getEmail());
                statement.setString(3, entity.getPassword());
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
            jdbcTemplate.update(UPDATE,
                    entity.getName(),
                    entity.getEmail(),
                    entity.getPassword(),
                    entity.getId());
        }

        return entity;
    }
}
