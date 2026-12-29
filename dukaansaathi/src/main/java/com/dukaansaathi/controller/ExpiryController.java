
package com.dukaansaathi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.dukaansaathi.model.StockBatch;
import com.dukaansaathi.service.ExpiryService;

@RestController
@RequestMapping("/api/expiry")
@CrossOrigin(origins = "*")
public class ExpiryController {

    private final ExpiryService expiryService;

    public ExpiryController(ExpiryService expiryService) {
        this.expiryService = expiryService;
    }

    // Get all stock batches
    @GetMapping
    public List<StockBatch> getAllBatches() {
        return expiryService.getAllBatches();
    }

    // Get expired batches
    @GetMapping("/expired")
    public List<StockBatch> getExpiredBatches() {
        return expiryService.getExpiredBatches();
    }

    // Get batches expiring within 30 days
    @GetMapping("/expiring")
    public List<StockBatch> getExpiringBatches() {
        return expiryService.getExpiringBatches();
    }
}