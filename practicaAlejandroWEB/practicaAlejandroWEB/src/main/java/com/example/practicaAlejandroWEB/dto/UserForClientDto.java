package com.example.practicaAlejandroWEB.dto;

import com.example.practicaAlejandroWEB.models.users.ENUM_ROLE;
import lombok.Data;

@Data
public class UserForClientDto {
    private Long id;
    private String username;
    private String email;
    private ENUM_ROLE role;
    private boolean enabled;

}
