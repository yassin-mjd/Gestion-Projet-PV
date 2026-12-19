package org.yassine.identityservice.dto;

public class AuthDtos {
    public record LoginRequest(String login, String password) {}
    public record RegisterRequest(String nom, String prenom, String email, String telephone, String password, String adresse) {}
    public record AuthResponse(String token, String nom, String prenom, String role, String email, String telephone) {}
}
