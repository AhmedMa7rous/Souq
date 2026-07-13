package com.e_commerce.souq.seller.service;

import com.e_commerce.souq.common.exception.DuplicateResourceException;
import com.e_commerce.souq.common.exception.IllegalStateTransitionException;
import com.e_commerce.souq.common.exception.ResourceNotFoundException;
import com.e_commerce.souq.seller.dto.CreateSellerRequest;
import com.e_commerce.souq.seller.dto.SellerResponse;
import com.e_commerce.souq.seller.dto.UpdateSellerRequest;
import com.e_commerce.souq.seller.entity.Seller;
import com.e_commerce.souq.seller.helper.SellerStatus;
import com.e_commerce.souq.seller.repository.SellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SellerService {
    private final SellerRepository sellerRepository;

    @Transactional  // overrides to a read-write transaction
    public SellerResponse register(CreateSellerRequest request) {
        // BUSINESS RULE: emails are unique checked it here not in the controller

        // this check exists to return a clean 409 instead of a DataIntegrityViolationException.
        if (sellerRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Seller", "email", request.email());

        }

        Seller seller = new Seller(request.displayName(),  request.legalName(), request.email());
        return SellerResponse.from(sellerRepository.save(seller));
    }

    @Transactional
    public SellerResponse update(Long id, UpdateSellerRequest request) {
        //BUSINESS RULE: Only what seller may change about himself
        Seller seller = findEntityOrThrow(id);
        seller.setDisplayName(request.displayName());
        seller.setLegalName(request.legalName());
        return SellerResponse.from(seller);
    }

    @Transactional
    public SellerResponse activate(Long id) {
        Seller seller = findEntityOrThrow(id);
        // BUSINESS RULE: only a PENDING seller can be activated
        if (seller.getStatus() != SellerStatus.PENDING) {
            throw new IllegalStateTransitionException(
                    "Seller", seller.getStatus().name(), SellerStatus.ACTIVE.name());
        }

        seller.setStatus(SellerStatus.ACTIVE);
        return SellerResponse.from(seller); // no save() needed
    }

    @Transactional
    public SellerResponse suspend(Long id) {
        Seller seller = findEntityOrThrow(id);
        if (seller.getStatus() == SellerStatus.SUSPENDED) {
            throw new IllegalStateTransitionException(
                    "Seller", seller.getStatus().name(), SellerStatus.SUSPENDED.name());
        }
        seller.setStatus(SellerStatus.SUSPENDED);
        return SellerResponse.from(seller);
    }

    public SellerResponse getById(Long id) {
        return SellerResponse.from(findEntityOrThrow(id));
    }

    public List<SellerResponse> getByStatus(SellerStatus status) {
        return sellerRepository.findByStatus(status)
                .stream()
                .map(SellerResponse::from)
                .toList();
    }

    // Entity stays package-private / internal so, it does NOT escape to the controller
    private Seller findEntityOrThrow(Long id) {
        return sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seller", id));
    }
}
