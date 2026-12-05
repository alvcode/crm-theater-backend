package crmtheater.layer.infrastructure.repository;

import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.repository.UserRepositoryInterface;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository implements UserRepositoryInterface {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public UserRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public UserEntity save(UserEntity user) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("email", user.getEmail())
                .addValue("phone", user.getPhone())
                .addValue("password", user.getPassword())
                .addValue("created_at", user.getCreatedAt())
                .addValue("updated_at", user.getUpdatedAt());

        if (user.isNew()) {
            String insertQuery = """
                    INSERT INTO users (email, phone, password, created_at, updated_at)
                    VALUES (:email, :phone, :password, :created_at, :updated_at)
                    RETURNING id
                    """;
            Integer id = this.jdbcTemplate.queryForObject(insertQuery, params, Integer.class);
            if (id != null) {
                user.setId(id);
            }
        } else {
            String updateQuery = """
                    UPDATE users
                    SET email = :email, phone = :phone, password = :password,
                        created_at = :created_at, updated_at = :updated_at
                    WHERE id = :id
                    """;
            params.addValue("id", user.getId());
            this.jdbcTemplate.update(updateQuery, params);
        }

        return user;
    }
}
