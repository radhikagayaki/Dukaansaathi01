
package com.dukaansaathi.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.dukaansaathi.model.Product;
import com.dukaansaathi.model.StockBatch;
import com.dukaansaathi.repository.ProductRepository;
import com.dukaansaathi.repository.StockBatchRepository;

@Service
public class StockBatchService {

    private final StockBatchRepository batchRepository;
    private final ProductRepository productRepository;
    private final CurrentUserService currentUserService;

    public StockBatchService(
            StockBatchRepository batchRepository,
            ProductRepository productRepository,
            CurrentUserService currentUserService) {

        this.batchRepository = batchRepository;
        this.productRepository = productRepository;
        this.currentUserService = currentUserService;
    }

    // Add a new stock batch
    public StockBatch addBatch(StockBatch batch) {

        String ownerId = currentUserService.getCurrentUserId();

        if (batch.getProductId() == null ||
                batch.getProductId().isBlank()) {
            throw new IllegalArgumentException("Product ID is required");
        }

        if (batch.getQuantity() <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }

        // Verify that the product belongs to the logged-in shopkeeper
        Product product = productRepository
                .findByIdAndOwnerId(batch.getProductId(), ownerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        if (batch.getPurchaseDate() == null) {
            batch.setPurchaseDate(LocalDate.now());
        }

        if (batch.getExpiryDate() != null &&
                batch.getExpiryDate().isBefore(batch.getPurchaseDate())) {
            throw new IllegalArgumentException(
                    "Expiry date cannot be before purchase date");
        }

        batch.setOwnerId(ownerId);
        batch.setProductName(product.getName());

        StockBatch savedBatch = batchRepository.save(batch);

        product.setQuantity(
                product.getQuantity() + batch.getQuantity());

        productRepository.save(product);

        return savedBatch;
    }

    // Get all stock batches of logged-in shopkeeper
    public List<StockBatch> getAllBatches() {

        String ownerId = currentUserService.getCurrentUserId();

        return batchRepository.findByOwnerId(ownerId);
    }

    // Get batches of a particular product
    public List<StockBatch> getProductBatches(String productId) {

        String ownerId = currentUserService.getCurrentUserId();

        // Verify product ownership
        productRepository.findByIdAndOwnerId(productId, ownerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        return batchRepository.findByOwnerIdAndProductId(
                ownerId, productId);
    }

    // Get expired batches
    public List<StockBatch> getExpiredBatches() {

        String ownerId = currentUserService.getCurrentUserId();

        return batchRepository.findByOwnerIdAndExpiryDateBefore(
                ownerId, LocalDate.now());
    }

    // Get batches expiring within the next 30 days
    public List<StockBatch> getExpiringBatches() {

        String ownerId = currentUserService.getCurrentUserId();

        LocalDate today = LocalDate.now();
        LocalDate next30Days = today.plusDays(30);

        return batchRepository.findByOwnerIdAndExpiryDateBetween(
                ownerId, today, next30Days);
    }

    // Check sufficient non-expired batch stock
    public void validateSale(
            String productId, double requiredQuantity) {

        String ownerId = currentUserService.getCurrentUserId();

        // Verify product ownership
        productRepository.findByIdAndOwnerId(productId, ownerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product not found"));

        List<StockBatch> batches =
                batchRepository.findByOwnerIdAndProductId(
                        ownerId, productId);

        // Products without batch tracking use normal product stock
        if (batches.isEmpty()) {
            return;
        }

        LocalDate today = LocalDate.now();

        double availableQuantity = batches.stream()
                .filter(batch -> batch.getQuantity() > 0)
                .filter(batch -> batch.getExpiryDate() == null ||
                        !batch.getExpiryDate().isBefore(today))
                .mapToDouble(StockBatch::getQuantity)
                .sum();

        if (availableQuantity + 0.000001 < requiredQuantity) {
            throw new IllegalArgumentException(
                    "Insufficient non-expired batch stock for product: "
                    + batches.get(0).getProductName()
                    + ". Available batch quantity: "
                    + availableQuantity);
        }
    }

    // Deduct stock using FEFO: First Expiry, First Out
    public void deductForSale(
            String productId, double soldQuantity) {

        String ownerId = currentUserService.getCurrentUserId();

        validateSale(productId, soldQuantity);

        List<StockBatch> batches =
                batchRepository.findByOwnerIdAndProductId(
                        ownerId, productId);

        // No batch records: normal product stock handles this
        if (batches.isEmpty()) {
            return;
        }

        LocalDate today = LocalDate.now();

        // Earliest expiry first
        batches.sort(
                Comparator.comparing(
                        StockBatch::getExpiryDate,
                        Comparator.nullsLast(
                                Comparator.naturalOrder()))
        );

        double remaining = soldQuantity;

        for (StockBatch batch : batches) {

            if (remaining <= 0.000001) {
                break;
            }

            if (batch.getQuantity() <= 0) {
                continue;
            }

            // Never sell expired stock
            if (batch.getExpiryDate() != null &&
                    batch.getExpiryDate().isBefore(today)) {
                continue;
            }

            double deduction = Math.min(
                    batch.getQuantity(), remaining);

            batch.setQuantity(
                    batch.getQuantity() - deduction);

            remaining -= deduction;

            batchRepository.save(batch);
        }

        if (remaining > 0.000001) {
            throw new IllegalArgumentException(
                    "Unable to deduct complete batch quantity");
        }
    }
}
