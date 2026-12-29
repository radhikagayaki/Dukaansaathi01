
package com.dukaansaathi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.dukaansaathi.model.Bill;
import com.dukaansaathi.service.BillService;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "*")
public class BillController {

    private final BillService service;

    public BillController(BillService service) {
        this.service = service;
    }

    // Get all bills of logged-in shopkeeper
    @GetMapping
    public List<Bill> all() {
        return service.all();
    }

    // Get unpaid bills
    @GetMapping("/unpaid")
    public List<Bill> unpaid() {
        return service.unpaid();
    }

    // Create new bill
    @PostMapping
    public Bill create(@RequestBody Bill bill) {
        return service.create(bill);
    }

    // Update payment status
    @PatchMapping("/{id}/status")
    public Bill status(
            @PathVariable String id,
            @RequestBody Map<String, String> body) {

        return service.updateStatus(
                id,
                body.get("paymentStatus")
        );
    }

    // Collect outstanding credit
    @PatchMapping("/{id}/collect")
    public Bill collect(
            @PathVariable String id,
            @RequestBody Map<String, Object> body) {

        Object amountValue = body.get("amount");

        if (!(amountValue instanceof Number)) {
            throw new IllegalArgumentException(
                    "Valid amount is required");
        }

        double amount = ((Number) amountValue).doubleValue();

        String method = (String) body.get("method");

        return service.collectCredit(id, amount, method);
    }
}
