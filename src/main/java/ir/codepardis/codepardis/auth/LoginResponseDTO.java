package ir.codepardis.codepardis.auth;

public record LoginResponseDTO(
        String accessToken,
        String tokenType
) {}