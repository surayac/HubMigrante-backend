package com.project.HubMigrante.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateDTO {
    private String name;

    @Email(message = "Invalid format")
    private String email;

    @Size (max = 8)
    private String password;

}
