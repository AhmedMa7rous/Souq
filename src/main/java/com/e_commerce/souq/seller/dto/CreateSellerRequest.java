package com.e_commerce.souq.seller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// What comes in from HTTP and use Bean Validation annotations enforce the constraints for database.
public record CreateSellerRequest(
        @NotBlank @Size(max = 200) String displayName,
        @NotBlank @Size(max = 255) String legalName,
        @NotBlank @Email @Size(max = 255) String email
 ) { }
