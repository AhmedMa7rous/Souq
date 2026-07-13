package com.e_commerce.souq.seller.controller;

import com.e_commerce.souq.seller.dto.CreateSellerRequest;
import com.e_commerce.souq.seller.dto.SellerResponse;
import com.e_commerce.souq.seller.dto.UpdateSellerRequest;
import com.e_commerce.souq.seller.helper.SellerStatus;
import com.e_commerce.souq.seller.service.SellerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("souq/api/v1/sellers")
public class SellerController {
    private final SellerService sellerService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED) // 201, not 200
    public SellerResponse registerSeller(@Valid @RequestBody CreateSellerRequest request) {
        return sellerService.register(request);
    }

    @GetMapping("/{id}")
    public SellerResponse getSellerById(@PathVariable Long id) {
        return sellerService.getById(id);
    }

    @GetMapping
    public List<SellerResponse> getSellerByStatus(@RequestParam SellerStatus status) {
        return sellerService.getByStatus(status);
    }

    @PutMapping("/{id}/update")
    public SellerResponse updateSeller(@PathVariable Long id, @Valid @RequestBody UpdateSellerRequest request) {
        return sellerService.update(id, request);
    }

    @PostMapping("/{id}/activate")
    public SellerResponse activateSeller(@PathVariable Long id) {
        return sellerService.activate(id);
    }

    @PostMapping("/{id}/suspend")
    public SellerResponse suspendSeller(@PathVariable Long id) {
        return sellerService.suspend(id);
    }

}
