package com.project.HubMigrante.dto.response;

import lombok.Getter;

@Getter
public class UpdatedUserResponseDTO extends UserResponseDTO {

    private final String token;

    public UpdatedUserResponseDTO(UserResponseDTO user, String token) {
        setId(user.getId());
        setName(user.getName());
        setEmail(user.getEmail());
        this.token = token;
    }
}
