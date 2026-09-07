package ir.codepardis.codepardis.contact;

import java.util.Map;

public record ContactResponseDTO(
   boolean success,
   String text,
   Map<String, String> errors
) {}

