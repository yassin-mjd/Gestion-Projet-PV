package org.yassine.identityservice.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.yassine.identityservice.dto.AuthDtos.AuthResponse;
import org.yassine.identityservice.dto.AuthDtos.LoginRequest;
import org.yassine.identityservice.dto.AuthDtos.RegisterRequest;
import org.yassine.identityservice.entities.Client;
import org.yassine.identityservice.entities.User;
import org.yassine.identityservice.repository.customerrepository;
import org.yassine.identityservice.role.role;
import org.yassine.identityservice.security.JwtService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final customerrepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        User user = repository
                .findFirstByEmailOrTelephoneOrNom(request.login(), request.login(), request.login())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Identifiants invalides"));
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Identifiants invalides");
        }
        String token = jwtService.generate(user);
        return new AuthResponse(token, user.getNom(), user.getPrenom(), user.getRole().name(), user.getEmail(), user.getTelephone());
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        Client client = Client.builder()
                .nom(request.nom())
                .prenom(request.prenom())
                .email(request.email())
                .telephone(request.telephone())
                .password(passwordEncoder.encode(request.password()))
                .role(role.Client)
                .adresse(request.adresse())
                .build();
        repository.save(client);
        String token = jwtService.generate(client);
        return new AuthResponse(token, client.getNom(), client.getPrenom(), client.getRole().name(), client.getEmail(), client.getTelephone());
    }
}
