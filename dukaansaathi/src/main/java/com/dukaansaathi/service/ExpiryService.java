
package com.dukaansaathi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dukaansaathi.model.StockBatch;

@Service
public class ExpiryService {

    private final StockBatchService stockBatchService;

    public ExpiryService(StockBatchService stockBatchService) {
        this.stockBatchService = stockBatchService;
    }

    // Get all expired stock batches
    public List<StockBatch> getExpiredBatches() {
        return stockBatchService.getExpiredBatches();
    }

    // Get stock batches expiring within 30 days
    public List<StockBatch> getExpiringBatches() {
        return stockBatchService.getExpiringBatches();
    }

    // Get all stock batches
    public List<StockBatch> getAllBatches() {
        return stockBatchService.getAllBatches();
    }
}
