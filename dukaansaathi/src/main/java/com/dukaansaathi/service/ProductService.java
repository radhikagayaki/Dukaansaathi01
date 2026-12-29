
package com.dukaansaathi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.dukaansaathi.model.Product;
import com.dukaansaathi.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;
    private final CurrentUserService currentUserService;

    public ProductService(
            ProductRepository repo,
            CurrentUserService currentUserService) {

        this.repo = repo;
        this.currentUserService = currentUserService;
    }

    // Get all products of logged-in shopkeeper
    public List<Product> all() {
        String ownerId = currentUserService.getCurrentUserId();
        return repo.findByOwnerId(ownerId);
    }

    // Get product by ID with ownership check
    public Product get(String id) {

        String ownerId = currentUserService.getCurrentUserId();

        return repo.findByIdAndOwnerId(id, ownerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found: " + id));
    }

    // Save or update product
    public Product save(Product p) {

        String ownerId = currentUserService.getCurrentUserId();

        if (p.getName() == null || p.getName().isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }

        if (p.getPrice() < 0 || p.getQuantity() < 0) {
            throw new IllegalArgumentException(
                    "Price and quantity cannot be negative");
        }

        // Verify ownership when updating an existing product
        if (p.getId() != null && !p.getId().isBlank()) {
            Product existing = get(p.getId());

            p.setOwnerId(existing.getOwnerId());
        } else {
            // Assign logged-in shopkeeper to new product
            p.setOwnerId(ownerId);
        }

        // Check duplicate barcode within this shopkeeper's products
        if (p.getBarcode() != null && !p.getBarcode().isBlank()) {

            String barcode = p.getBarcode().trim();

            Optional<Product> existing =
                    repo.findByBarcodeAndOwnerId(barcode, ownerId);

            if (existing.isPresent()
                    && !existing.get().getId().equals(p.getId())) {

                throw new IllegalArgumentException(
                        "This barcode is already assigned to another product");
            }

            p.setBarcode(barcode);
        }

        return repo.save(p);
    }

    // Find product using barcode
    public Product getByBarcode(String barcode) {

        String ownerId = currentUserService.getCurrentUserId();

        if (barcode == null || barcode.isBlank()) {
            throw new IllegalArgumentException("Barcode is required");
        }

        return repo.findByBarcodeAndOwnerId(
                barcode.trim(), ownerId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No product found with barcode: " + barcode));
    }

    // Restock product
    public Product restock(String id, double addedQuantity) {

        if (addedQuantity <= 0) {
            throw new IllegalArgumentException(
                    "Added quantity must be greater than zero");
        }

        Product product = get(id);

        product.setQuantity(
                product.getQuantity() + addedQuantity);

        return repo.save(product);
    }

    // Delete only shopkeeper's own product
    public void delete(String id) {

        Product product = get(id);

        repo.delete(product);
    }

    // Count products belonging to logged-in shopkeeper
    public long count() {

        String ownerId = currentUserService.getCurrentUserId();

        return repo.findByOwnerId(ownerId).size();
    }
}