package crmtheater.response.auth;

import crmtheater.layer.application.DTO.user.UserDTO;

public record UserResponse(
        int id,
        String email,
        Long phone,
        String created_at,
        String updated_at
) {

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
