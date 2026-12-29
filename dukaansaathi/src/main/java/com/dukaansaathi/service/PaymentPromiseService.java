
package com.dukaansaathi.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.dukaansaathi.model.Bill;
import com.dukaansaathi.model.Customer;
import com.dukaansaathi.model.PaymentPromise;
import com.dukaansaathi.repository.BillRepository;
import com.dukaansaathi.repository.CustomerRepository;
import com.dukaansaathi.repository.PaymentPromiseRepository;

@Service
public class PaymentPromiseService {

    private final PaymentPromiseRepository promises;
    private final BillRepository bills;
    private final CustomerRepository customers;
    private final CurrentUserService currentUserService;

    public PaymentPromiseService(
            PaymentPromiseRepository promises,
            BillRepository bills,
            CustomerRepository customers,
            CurrentUserService currentUserService) {

        this.promises = promises;
        this.bills = bills;
        this.customers = customers;
        this.currentUserService = currentUserService;
    }

    // Create a payment promise
    public PaymentPromise create(PaymentPromise request) {

        String ownerId = currentUserService.getCurrentUserId();

        if (request.getCustomerPhone() == null ||
                request.getCustomerPhone().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Customer phone is required");
        }

        if (request.getPromisedDate() == null) {
            throw new IllegalArgumentException(
                    "Promised payment date is required");
        }

        if (request.getPromisedDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Promised date cannot be in the past");
        }

        String phone = request.getCustomerPhone().trim();

        Customer customer = customers.findByPhoneAndOwnerId(phone, ownerId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Customer not found"));

        String type = request.getPromiseType();

        if (type == null) {
            throw new IllegalArgumentException(
                    "Promise type is required");
        }

        type = type.trim().toUpperCase();

        if (!type.equals("BILL_WISE") &&
                !type.equals("CUSTOMER_WISE")) {

            throw new IllegalArgumentException(
                    "Promise type must be BILL_WISE or CUSTOMER_WISE");
        }

        if (type.equals("BILL_WISE")) {

            if (request.getBillId() == null ||
                    request.getBillId().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Bill ID is required for bill-wise promise");
            }

            Bill bill = bills.findByIdAndOwnerId(
                    request.getBillId(), ownerId)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Bill not found"));

            if (!phone.equals(bill.getCustomerPhone())) {
                throw new IllegalArgumentException(
                        "Bill does not belong to this customer");
            }

            if (bill.getCreditAmount() <= 0) {
                throw new IllegalArgumentException(
                        "This bill has no outstanding credit");
            }

        } else {

            boolean hasOutstanding = bills.findByOwnerId(ownerId).stream()
                    .anyMatch(b -> phone.equals(b.getCustomerPhone())
                            && b.getCreditAmount() > 0);

            if (!hasOutstanding) {
                throw new IllegalArgumentException(
                        "Customer has no outstanding credit");
            }

            request.setBillId(null);
        }

        // Set promise ownership and details
        request.setOwnerId(ownerId);
        request.setCustomerPhone(phone);
        request.setCustomerName(customer.getName());
        request.setPromiseType(type);
        request.setStatus("ACTIVE");
        request.setCreatedAt(LocalDateTime.now());

        return promises.save(request);
    }

    // Get all promises of logged-in shopkeeper
    public List<PaymentPromise> all() {

        String ownerId = currentUserService.getCurrentUserId();

        return promises.findByOwnerId(ownerId);
    }

    // Get promises for a particular customer
    public List<PaymentPromise> byCustomer(String phone) {

        String ownerId = currentUserService.getCurrentUserId();

        return promises.findByOwnerIdAndCustomerPhone(
                ownerId, phone);
    }

    // Cancel a promise
    public PaymentPromise cancel(String id) {

        String ownerId = currentUserService.getCurrentUserId();

        PaymentPromise promise = promises.findByIdAndOwnerId(id, ownerId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Payment promise not found"));

        if (!"ACTIVE".equalsIgnoreCase(promise.getStatus())) {
            throw new IllegalArgumentException(
                    "Only active promises can be cancelled");
        }

        promise.setStatus("CANCELLED");

        return promises.save(promise);
    }
}
