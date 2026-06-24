package com.hospital.management;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/bills")
public class BillingController {

    @Autowired
    private BillingService service;

    @Operation(summary = "Create a new bill")
    @PostMapping
    public BillingEntity saveBill(@RequestBody BillingEntity bill) {
        return service.saveBill(bill);
    }

    @Operation(summary = "Get all bills")
    @GetMapping
    public List<BillingEntity> getBills() {
        return service.getAllBills();
    }

    @Operation(summary = "Delete bill by ID")
    @DeleteMapping("/{id}")
    public String deleteBill(@PathVariable Long id) {
        service.deleteBill(id);
        return "Bill Deleted Successfully";
    }
}