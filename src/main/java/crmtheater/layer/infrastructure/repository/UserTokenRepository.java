package crmtheater.layer.infrastructure.repository;

import crmtheater.layer.domain.entity.UserTokenEntity;
import crmtheater.layer.domain.repository.UserTokenRepositoryInterface;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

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
}
