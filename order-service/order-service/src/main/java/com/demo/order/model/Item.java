package com.demo.order.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("items")
public record Item(
        @Id Long id,
        @NotBlank String name,
        @NotNull @Positive Double price,
        // NO lo marcamos @NotNull para que pueda auto-llenarse en el servicio
        LocalDateTime createdAt
) {}

