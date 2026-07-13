package com.e_commerce.souq.seller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Only what a seller may change about themselves but Email is excluded —
// because changing a unique login identifier is its own operation with its own rules.
public record UpdateSellerRequest(
        @NotBlank @Size(max = 200) String displayName,
        @NotBlank @Size(max = 255) String legalName
) { }
