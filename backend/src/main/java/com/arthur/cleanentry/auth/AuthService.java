package com.arthur.cleanentry.auth;

import com.arthur.cleanentry.auth.dto.LoginRequest;
import com.arthur.cleanentry.auth.dto.LoginResponse;
import com.arthur.cleanentry.auth.dto.RegisterRequest;
import com.arthur.cleanentry.auth.dto.RegisterResponse;
import com.arthur.cleanentry.auth.exception.EmailAlreadyExistsException;
import com.arthur.cleanentry.auth.exception.InvalidCredentialsException;
import com.arthur.cleanentry.auth.exception.PasswordTooLongException;
import com.arthur.cleanentry.security.JwtService;
import com.arthur.cleanentry.user.User;
import com.arthur.cleanentry.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hibernate.exception.ConstraintViolationException;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException();
        }

        // BCrypt suporta senhas de até 72 bytes, não necessariamente 72 caracteres
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new PasswordTooLongException();
        }

        User user = new User();

        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.password()));

        User savedUser;

        try {
            // força a execução do INSERT para detectar conflitos de unicidade antes do encerramento da transação
            savedUser = userRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException ex) {

            if (ex.getCause() instanceof ConstraintViolationException violation
                    && "users_email_key".equals(violation.getConstraintName())) {

                throw new EmailAlreadyExistsException();
            }

            throw ex;
        }

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {

        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new InvalidCredentialsException();
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new InvalidCredentialsException();
        }

        String token = jwtService.generateToken(user.getId());

        return new LoginResponse(
                token,
                "Bearer",
                jwtService.getExpirationInSeconds()
        );
    }
}