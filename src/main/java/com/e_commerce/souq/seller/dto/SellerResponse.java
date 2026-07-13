package com.e_commerce.souq.seller.dto;

import com.e_commerce.souq.seller.entity.Seller;
import com.e_commerce.souq.seller.helper.SellerStatus;

import java.time.OffsetDateTime;

// What goes OUT
public record SellerResponse(
        Long id,
        String displayName,
        String legalName,
        String email,
        SellerStatus status,
        Integer commissionBps,
        OffsetDateTime createdAt
) {
    public static SellerResponse from(Seller seller) {
        return new SellerResponse(
                seller.getId(),
                seller.getDisplayName(),
                seller.getLegalName(),
                seller.getEmail(),
                seller.getStatus(),
                seller.getCommissionBps(),
                seller.getCreatedAt()
        );
    }
}
