package br.edu.infnet.secondperformancetest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(
        @NotBlank @Size(max = 140) String title,
        @Size(max = 4000) String description,
        boolean done
) {}
