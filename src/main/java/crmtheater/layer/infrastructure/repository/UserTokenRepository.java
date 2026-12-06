package crmtheater.layer.infrastructure.repository;

import crmtheater.layer.domain.entity.UserTokenEntity;
import crmtheater.layer.domain.repository.UserTokenRepositoryInterface;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class UserTokenRepository implements UserTokenRepositoryInterface {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public UserTokenRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public UserTokenEntity create(UserTokenEntity userTokenEntity) {
        String query = """
                insert into user_tokens (user_id, token, refresh_token, expired_at)
                            values (:user_id, :token, :refresh_token, :expired_at)
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("user_id", userTokenEntity.getUserId())
                .addValue("token", userTokenEntity.getToken())
                .addValue("refresh_token", userTokenEntity.getRefreshToken())
                .addValue("expired_at", userTokenEntity.getExpiredAt());

        this.jdbcTemplate.update(query, params);

        return userTokenEntity;
    }

    @Override
    public UserTokenEntity getByTokenAndRefreshToken(String token, String refreshToken) {
        String query = """
                select * from user_tokens where token = :token and refresh_token = :refresh_token
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("token", token)
                .addValue("refresh_token", refreshToken);

        return this.jdbcTemplate.query(query, params, this::map)
                .stream()
                .findFirst()
                .orElse(null);
    }

    private UserTokenEntity map(ResultSet rs, int rowNum) throws SQLException {
        return new UserTokenEntity(
                rs.getInt("user_id"),
                rs.getString("token"),
                rs.getString("refresh_token"),
                rs.getInt("expired_at")
        );
    }
}
