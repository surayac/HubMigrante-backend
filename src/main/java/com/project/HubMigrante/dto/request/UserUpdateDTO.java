package com.project.HubMigrante.dto.request;

import lombok.Data;

@Data
public class UserUpdateDTO {
    private String name;
    private String email;
    private String password;

}
