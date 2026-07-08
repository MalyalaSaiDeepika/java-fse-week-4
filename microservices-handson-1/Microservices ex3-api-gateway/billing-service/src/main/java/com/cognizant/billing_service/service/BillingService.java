package com.cognizant.billing_service.service;

import com.cognizant.billing_service.model.Billing;

import java.util.ArrayList;
import java.util.List;

public class BillingService {

    private final List<Billing> bills = new ArrayList<>();

    public BillingService() {

        bills.add(new Billing(1, "Deepika", 2500.00));
        bills.add(new Billing(2, "Rahul", 1800.50));
        bills.add(new Billing(3, "Priya", 3200.75));
    }

    public List<Billing> getBills() {
        return bills;
    }

    public Billing getBill(int id) {

        return bills.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }
}