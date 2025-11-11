package com.project.HubMigrante.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequestDTO {
    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid format")
    private String email;

    @NotBlank(message = "Password is mandatory")
    @Size(max = 8, message = "Password should be between 4 and 8 characters")
    private String password;

}
