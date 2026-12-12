package crmtheater.layer.infrastructure.repository;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import crmtheater.layer.domain.dict.rbac.UserRoleEnum;
import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.repository.RbacRepositoryInterface;

@Repository
public class RbacRepository implements RbacRepositoryInterface {

private final NamedParameterJdbcTemplate jdbcTemplate;

    public RbacRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void assignRoles(UserEntity userEntity, List<UserRoleEnum> roles) {
        String query = """
            insert into rbac_assignments (item_name, user_id, created_at)
            values (:item_name, :user_id, :now)
            ON CONFLICT DO NOTHING
        """;

        MapSqlParameterSource[] batchParams = roles.stream()
                .map(role -> new MapSqlParameterSource()
                        .addValue("item_name", role.getValue())
                        .addValue("user_id", userEntity.getId())
                        .addValue("now", LocalDateTime.ofInstant(Instant.now(), ZoneOffset.UTC)))
                .toArray(MapSqlParameterSource[]::new);

        this.jdbcTemplate.batchUpdate(query, batchParams);
    }
}
