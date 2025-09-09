package com.example.crm.CrmApplication.controller;




import com.example.crm.CrmApplication.model.Customer;
import com.example.crm.CrmApplication.model.Order;
import com.example.crm.CrmApplication.repository.CustomerRepository;
import com.example.crm.CrmApplication.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DataIngestionController {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    public DataIngestionController(CustomerRepository customerRepository, OrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
    }

    @PostMapping("/customers")
    public ResponseEntity<String> ingestCustomer(@RequestBody Customer customer) {
        try {
            List<Customer> existing = customerRepository.findByEmail(customer.getEmail());
            if (existing.size() >= 2) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Error: Maximum of 2 customers allowed per email");
            }

            customerRepository.save(customer);
            return ResponseEntity.ok("Customer saved successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while saving customer: " + e.getMessage());
        }
    }

    @PostMapping("/orders")
    public ResponseEntity<String> ingestOrder(@RequestBody Order order) {
        try {
            orderRepository.save(order);
            return ResponseEntity.ok("Order saved successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while saving order: " + e.getMessage());
        }
    }

    @GetMapping("/orders/{email}")
    public ResponseEntity<?> getOrdersByCustomerEmail(@PathVariable String email) {
        try {
            List<Customer> customers = customerRepository.findByEmail(email);
            if (customers.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No customer found with email: " + email);
            }

            List<Order> orders = orderRepository.findAll().stream()
                    .filter(order -> customers.stream()
                            .anyMatch(customer -> customer.getId().equals(order.getCustomerId())))
                    .toList();

            return ResponseEntity.ok(orders);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while fetching orders: " + e.getMessage());
        }
    }
}
