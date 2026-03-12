package com.agri.agri_supply.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.agri.agri_supply.entity.Location;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {

    // Find location by code e.g "KIG"
    Optional<Location> findByCode(String code);

    // Find all locations by level e.g "PROVINCE", "DISTRICT"
    List<Location> findByLevel(String level);

    // Find all children of a parent location
    List<Location> findByParent_Id(Long parentId);

    // Check if location code already exists
    boolean existsByCode(String code);

    // Find province of a village by traversing parent chain
    @Query("SELECT l FROM Location l WHERE l.level = 'PROVINCE' " +
           "AND (l.code = :identifier OR LOWER(l.name) = LOWER(:identifier))")
    List<Location> findProvinceByCodeOrName(@Param("identifier") String identifier);
}