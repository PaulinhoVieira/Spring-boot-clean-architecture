package code.clean.exemplo.application.dto;

import java.time.LocalDate;

public record TaskResponseDTO(
    Long id,
    String description,
    boolean completed,
    boolean expired,
    LocalDate createdAt
) {}
