package com.cognizant.billing_service.controller;

import com.cognizant.billing_service.model.Billing;
import com.cognizant.billing_service.service.BillingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/billing")
public class BillingController {

    private final BillingService service = new BillingService();

    @GetMapping
    public List<Billing> getBills() {
        return service.getBills();
    }

    @GetMapping("/{id}")
    public Billing getBill(@PathVariable int id) {
        return service.getBill(id);
    }
}