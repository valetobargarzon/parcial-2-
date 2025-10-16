package com.demo.sales.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("sales")
public record Sale(
        @Id Long id,
        @NotNull Long orderId,
        @Positive Double total,
        @NotBlank String paymentMethod, // "CASH", "CARD", "TRANSFER"
        @Column("created_at") LocalDateTime createdAt
) {}
