package com.agri.agri_supply.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agri.agri_supply.entity.Location;
import com.agri.agri_supply.repository.LocationRepository;

@Service
@Transactional
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    // Save any location level
    // Province  → no parent required
    // District  → parent must be a PROVINCE
    // Sector    → parent must be a DISTRICT
    // Cell      → parent must be a SECTOR
    // Village   → parent must be a CELL
    public Location save(Location location) {

        if (locationRepository.existsByCode(location.getCode())) {
            throw new RuntimeException("Location code already exists: " + location.getCode());
        }

        // Validate parent based on level
        switch (location.getLevel().toUpperCase()) {
            case "PROVINCE":
                // Province has no parent
                location.setParent(null);
                break;
            case "DISTRICT":
                // District must have a Province parent
                validateParent(location, "PROVINCE");
                break;
            case "SECTOR":
                // Sector must have a District parent
                validateParent(location, "DISTRICT");
                break;
            case "CELL":
                // Cell must have a Sector parent
                validateParent(location, "SECTOR");
                break;
            case "VILLAGE":
                // Village must have a Cell parent
                validateParent(location, "CELL");
                break;
            default:
                throw new RuntimeException("Invalid level: " + location.getLevel() +
                    ". Must be PROVINCE, DISTRICT, SECTOR, CELL or VILLAGE");
        }
        return locationRepository.save(location);
    }

    // Helper - checks parent exists and is the correct level
    private void validateParent(Location location, String expectedParentLevel) {
        if (location.getParent() == null || location.getParent().getId() == null) {
            throw new RuntimeException(location.getLevel() + " requires a " + expectedParentLevel + " parent");
        }
        Location parent = locationRepository.findById(location.getParent().getId())
            .orElseThrow(() -> new RuntimeException("Parent location not found"));
        if (!parent.getLevel().equalsIgnoreCase(expectedParentLevel)) {
            throw new RuntimeException("Parent must be a " + expectedParentLevel +
                " but found: " + parent.getLevel());
        }
    }

    // Get all locations
    public List<Location> getAll() {
        return locationRepository.findAll();
    }

    // Get location by id
    public Location getById(Long id) {
        return locationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Location not found with id: " + id));
    }

    // Get all provinces
    public List<Location> getProvinces() {
        return locationRepository.findByLevel("PROVINCE");
    }

    // Get all districts
    public List<Location> getDistricts() {
        return locationRepository.findByLevel("DISTRICT");
    }

    // Get all sectors
    public List<Location> getSectors() {
        return locationRepository.findByLevel("SECTOR");
    }

    // Get all cells
    public List<Location> getCells() {
        return locationRepository.findByLevel("CELL");
    }

    // Get all villages
    public List<Location> getVillages() {
        return locationRepository.findByLevel("VILLAGE");
    }

    // Get children of a location e.g districts of a province
    public List<Location> getChildren(Long parentId) {
        return locationRepository.findByParent_Id(parentId);
    }

    // Delete location
    public void delete(Long id) {
        if (!locationRepository.existsById(id)) {
            throw new RuntimeException("Location not found with id: " + id);
        }
        locationRepository.deleteById(id);
    }
}