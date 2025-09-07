package br.edu.infnet.secondperformancetest.dto;

import java.time.OffsetDateTime;

public record TaskResponse(
        Long id, String title, String description, boolean done,
        OffsetDateTime createdAt, OffsetDateTime updatedAt
) {}
