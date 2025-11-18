package com.loveletter.auth_service.service;

import com.loveletter.auth_service.dto.AuthResponse;
import com.loveletter.auth_service.dto.LoginRequest;
import com.loveletter.auth_service.dto.RegisterRequest;
import com.loveletter.auth_service.model.User;
import com.loveletter.auth_service.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    /**
     * Lida com o registro de um novo usuário.
     * Codifica a senha e salva no banco de dados.
     * Retorna um token JWT após registro bem-sucedido.
     */
    public AuthResponse register(RegisterRequest request) {
        var user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);

        var jwtToken = jwtService.generateToken(user.getId().toString(), user.getEmail());

        return AuthResponse.builder()
                .token(jwtToken)
                .build();
    }

    /**
     * Lida com o login de um usuário.
     * Valida o e-mail e a senha, e retorna um token JWT se válido.
     */
    public AuthResponse login(LoginRequest request) {
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Usuário não encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Senha inválida");
        }

        var jwtToken = jwtService.generateToken(user.getId().toString(), user.getEmail());

        return AuthResponse.builder()
                .token(jwtToken)
                .build();
    }
}
