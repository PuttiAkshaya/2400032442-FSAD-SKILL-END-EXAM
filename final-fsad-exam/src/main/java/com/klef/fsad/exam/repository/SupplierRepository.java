package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.entity.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}