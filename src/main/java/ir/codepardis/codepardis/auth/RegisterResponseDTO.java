package ir.codepardis.codepardis.auth;

import java.util.Map;

public record RegisterResponseDTO(
        boolean success,
        String text,
        Map<String, String> errors
) {
}
