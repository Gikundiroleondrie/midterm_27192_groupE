package com.agri.agri_supply.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agri.agri_supply.entity.Location;
import com.agri.agri_supply.service.LocationService;

@RestController
@RequestMapping("/api/locations")
public class LocationController {

    @Autowired
    private LocationService locationService;

    // POST /api/locations - save any location level
    @PostMapping
    public ResponseEntity<Location> create(@RequestBody Location location) {
        return ResponseEntity.ok(locationService.save(location));
    }

    // GET /api/locations - get all locations
    @GetMapping
    public ResponseEntity<List<Location>> getAll() {
        return ResponseEntity.ok(locationService.getAll());
    }

    // GET /api/locations/1 - get one location by id
    @GetMapping("/{id}")
    public ResponseEntity<Location> getById(@PathVariable Long id) {
        return ResponseEntity.ok(locationService.getById(id));
    }

    // GET /api/locations/provinces - get all provinces
    @GetMapping("/provinces")
    public ResponseEntity<List<Location>> getProvinces() {
        return ResponseEntity.ok(locationService.getProvinces());
    }

    // GET /api/locations/districts - get all districts
    @GetMapping("/districts")
    public ResponseEntity<List<Location>> getDistricts() {
        return ResponseEntity.ok(locationService.getDistricts());
    }

    // GET /api/locations/sectors - get all sectors
    @GetMapping("/sectors")
    public ResponseEntity<List<Location>> getSectors() {
        return ResponseEntity.ok(locationService.getSectors());
    }

    // GET /api/locations/cells - get all cells
    @GetMapping("/cells")
    public ResponseEntity<List<Location>> getCells() {
        return ResponseEntity.ok(locationService.getCells());
    }

    // GET /api/locations/villages - get all villages
    @GetMapping("/villages")
    public ResponseEntity<List<Location>> getVillages() {
        return ResponseEntity.ok(locationService.getVillages());
    }

    // GET /api/locations/1/children - get children of a location
    @GetMapping("/{id}/children")
    public ResponseEntity<List<Location>> getChildren(@PathVariable Long id) {
        return ResponseEntity.ok(locationService.getChildren(id));
    }

    // DELETE /api/locations/1 - delete a location
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        locationService.delete(id);
        return ResponseEntity.ok("Location deleted successfully");
    }
}
