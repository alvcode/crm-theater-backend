package crmtheater.response.auth;

import crmtheater.layer.application.DTO.user.UserDTO;

import java.time.format.DateTimeFormatter;

public record UserResponse(
        int id,
        String email,
        Long phone,
        String created_at,
        String updated_at
) {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public static UserResponse from(UserDTO in) {
        return new UserResponse(
                in.id(),
                in.email(),
                in.phone(),
                in.createdAt().toString(),
                in.updatedAt().toString()
        );
    }
}
