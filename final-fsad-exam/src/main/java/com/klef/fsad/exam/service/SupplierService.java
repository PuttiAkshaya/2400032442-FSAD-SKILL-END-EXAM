package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.entity.Supplier;
import com.klef.fsad.exam.repository.SupplierRepository;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository repo;

    // Insert
    public Supplier saveSupplier(Supplier s) {
        return repo.save(s);
    }

    // Update
    public Supplier updateSupplier(Long id, String name, String status) {
        Supplier s = repo.findById(id).orElse(null);
        if (s != null) {
            if (name != null) s.setName(name);
            if (status != null) s.setStatus(status);
            return repo.save(s);
        }
        return null;
    }
}