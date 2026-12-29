
package com.dukaansaathi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.dukaansaathi.model.PaymentPromise;
import com.dukaansaathi.service.PaymentPromiseService;

@RestController
@RequestMapping("/api/payment-promises")
@CrossOrigin(origins = "*")
public class PaymentPromiseController {

    private final PaymentPromiseService service;

    public PaymentPromiseController(PaymentPromiseService service) {
        this.service = service;
    }

    // Create payment promise
    @PostMapping
    public PaymentPromise create(
            @RequestBody PaymentPromise request) {

        return service.create(request);
    }

    // Get all promises of logged-in shopkeeper
    @GetMapping
    public List<PaymentPromise> getAll() {
        return service.all();
    }

    // Get promises for a particular customer
    @GetMapping("/customer/{phone}")
    public List<PaymentPromise> byCustomer(
            @PathVariable String phone) {

        return service.byCustomer(phone);
    }

    // Cancel payment promise
    @PatchMapping("/{id}/cancel")
    public PaymentPromise cancel(
            @PathVariable String id) {

        return service.cancel(id);
    }
}
