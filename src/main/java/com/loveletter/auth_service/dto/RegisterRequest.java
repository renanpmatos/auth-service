package com.loveletter.auth_service.dto;

import com.loveletter.auth_service.model.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Cria getters/setters/toString
@Builder // Permite usar o padrão builder
@AllArgsConstructor // Construtor com todos os campos
@NoArgsConstructor  // Construtor vazio
public class RegisterRequest {
    private String email;
    private String password;
    private UserRole role;
}