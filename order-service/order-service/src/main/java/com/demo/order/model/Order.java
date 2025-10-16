package com.demo.order.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("orders")
public record Order(
        @Id Long id,
        @NotBlank String customerName,
        @NotBlank String address,
        @NotBlank String status, // CREATED, CONFIRMED, CANCELLED, PAID
        @Column("created_at") LocalDateTime createdAt
) {}

