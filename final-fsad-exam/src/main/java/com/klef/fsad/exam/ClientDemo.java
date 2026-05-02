package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.klef.fsad.exam.entity.Supplier;
import com.klef.fsad.exam.service.SupplierService;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner {

    @Autowired
    private SupplierService service;

    @Override
    public void run(String... args) throws Exception {

        // Insert
        Supplier s = new Supplier("ABC Ltd", "Electronics", new Date(), "Active");
        service.saveSupplier(s);

        // Update
        service.updateSupplier(1L, "ABC Updated", "Inactive");

        System.out.println("Done...");
    }
}