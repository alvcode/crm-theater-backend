package crmtheater.layer.application.DTO.user;

import java.time.Instant;

public record UserDTO(
        int id,
        String email,
        Long phone,
        Instant createdAt,
        Instant updatedAt
) {
}
