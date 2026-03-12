package com.agri.agri_supply.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.agri.agri_supply.entity.Supplier;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    // Check if supplier email already exists before saving
    boolean existsByContactEmail(String contactEmail);

    // Get suppliers by province code OR name
    // Traverses: Supplier → Village → Cell → Sector → District → Province
    @Query("SELECT s FROM Supplier s WHERE " +
           "s.location.parent.parent.parent.parent.code = :identifier " +
           "OR LOWER(s.location.parent.parent.parent.parent.name) = LOWER(:identifier)")
    List<Supplier> findByProvinceCodeOrName(@Param("identifier") String identifier);
}