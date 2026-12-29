
package com.dukaansaathi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.dukaansaathi.model.Customer;
import com.dukaansaathi.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Customer> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping
    public Customer create(@RequestBody Customer customer) {
        return service.create(customer);
    }

    @PutMapping("/{id}")
    public Customer update(
            @PathVariable String id,
            @RequestBody Customer customer) {
        return service.update(id, customer);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "Customer deleted successfully";
    }
}
