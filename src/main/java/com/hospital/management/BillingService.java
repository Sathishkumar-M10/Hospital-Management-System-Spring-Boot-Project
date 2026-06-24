package com.hospital.management;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BillingService {

    @Autowired
    private BillingRepository repository;

    // 1. Fixed: Changed saveAll() to save() for a single bill object
    public BillingEntity saveBill(BillingEntity bill) {
        return repository.save(bill); 
    }

    // 2. Fixed: This will now work once your BillingRepository extends JpaRepository
    public List<BillingEntity> getAllBills() {
        return repository.findAll();
    }
    
    public void deleteBill(Long id) {
        repository.deleteById(id);
    }
}