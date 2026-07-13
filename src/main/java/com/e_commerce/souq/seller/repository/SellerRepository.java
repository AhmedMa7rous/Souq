package com.e_commerce.souq.seller.repository;

import com.e_commerce.souq.seller.entity.Seller;
import com.e_commerce.souq.seller.helper.SellerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {
    // search for a seller by email because email is unique
    Optional<Seller> findByEmail(String email);

    // Check if this seller exists or not
    boolean existsByEmail(String email);

    // listing by lifecycle state for Admin or Operation
    List<Seller> findByStatus(SellerStatus status);
}
