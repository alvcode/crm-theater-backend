package crmtheater.layer.infrastructure.repository;

import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.repository.UserRepositoryInterface;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Repository
public class UserRepository implements UserRepositoryInterface {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public UserRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public boolean existsSomeUsers() {
        String query = """
                select exists(select 1 from users)
                """;

        Boolean exists = this.jdbcTemplate.query(query, rs -> rs.next() && rs.getBoolean(1));

        return Boolean.TRUE.equals(exists);
    }

    @Override
    public boolean existsByEmail(String email) {
        String query = """
                select exists(select 1 from users u where u.email = :email)
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("email", email);

        Boolean exists = this.jdbcTemplate.queryForObject(query, params, Boolean.class);

        return Boolean.TRUE.equals(exists);
    }

    @Override
    public UserEntity getByEmail(String email) {
        String query = """
                select * from users u where u.email = :email
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("email", email);

        return this.jdbcTemplate.query(query, params, this::mapUser)
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Override
    public UserEntity getByToken(String token, int expiredAt) {
        String query = """
                select u.* from users u
                inner join user_tokens ut on u.id = ut.user_id
                where ut.token = :token and ut.expired_at > :expired_at
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("token", token)
                .addValue("expired_at", expiredAt);

        return this.jdbcTemplate.query(query, params, this::mapUser)
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Override
    public UserEntity save(UserEntity user) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("email", user.getEmail())
                .addValue("phone", user.getPhone())
                .addValue("password", user.getPassword())
                .addValue("created_at", LocalDateTime.ofInstant(user.getCreatedAt(), ZoneOffset.UTC))
                .addValue("updated_at", LocalDateTime.ofInstant(user.getUpdatedAt(), ZoneOffset.UTC));

        if (user.isNew()) {
            String query = """
                    INSERT INTO users (email, phone, password, created_at, updated_at)
                    VALUES (:email, :phone, :password, :created_at, :updated_at)
                    RETURNING id
                    """;
            Integer id = this.jdbcTemplate.queryForObject(query, params, Integer.class);
            if (id != null) {
                user.setId(id);
            }
        } else {
            String query = """
                    UPDATE users
                    SET email = :email, phone = :phone, password = :password,
                        created_at = :created_at, updated_at = :updated_at
                    WHERE id = :id
                    """;
            params.addValue("id", user.getId());
            this.jdbcTemplate.update(query, params);
        }

        return user;
    }

    private UserEntity mapUser(ResultSet rs, int rowNum) throws SQLException {
        return new UserEntity(
                rs.getInt("id"),
                rs.getString("email"),
                rs.getObject("phone", Long.class),
                rs.getString("password"),
                toInstant(rs.getTimestamp("created_at")),
                toInstant(rs.getTimestamp("updated_at"))
        );
    }

    private Instant toInstant(Timestamp timestamp) {
        return timestamp != null ? timestamp.toInstant() : null;
    }
}
