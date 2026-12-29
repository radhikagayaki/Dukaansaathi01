
package com.dukaansaathi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.dukaansaathi.model.StockBatch;
import com.dukaansaathi.service.StockBatchService;

@RestController
@RequestMapping("/api/stock-batches")
@CrossOrigin(origins = "*")
public class StockBatchController {

    private final StockBatchService service;

    public StockBatchController(StockBatchService service) {
        this.service = service;
    }

    // Add new stock batch
    @PostMapping
    public StockBatch addBatch(@RequestBody StockBatch batch) {
        return service.addBatch(batch);
    }

    // Get all batches
    @GetMapping
    public List<StockBatch> getAllBatches() {
        return service.getAllBatches();
    }

    // Get batches of a particular product
    @GetMapping("/product/{productId}")
    public List<StockBatch> getProductBatches(
            @PathVariable String productId) {
        return service.getProductBatches(productId);
    }

    // Get expired batches
    @GetMapping("/expired")
    public List<StockBatch> getExpiredBatches() {
        return service.getExpiredBatches();
    }

    // Get batches expiring within 30 days
    @GetMapping("/expiring")
    public List<StockBatch> getExpiringBatches() {
        return service.getExpiringBatches();
    }
}
