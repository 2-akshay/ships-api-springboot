package com.shipping.management.controller;

import com.shipping.management.model.Ship;
import com.shipping.management.service.ShipService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/ships")
public class ShipController {

    private final ShipService shipService;



    public ShipController(ShipService shipService) {
        this.shipService = shipService;
    }


    @GetMapping
    public ResponseEntity<List<Ship>> getAllShips() {
        return ResponseEntity.ok(shipService.getAllShips());
    }


    @PostMapping
    public ResponseEntity<Ship> addShip(@Valid @RequestBody Ship ship) {

        Ship createdShip = shipService.addShip(ship);
        return ResponseEntity.status(201).body(createdShip);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Ship> getShipById(@PathVariable int id) {


        return shipService.getShipById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Ship> updateShip(@PathVariable int id, @Valid @RequestBody Ship shipDetails) {
        return shipService.updateShip(id, shipDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShip(@PathVariable int id) {
        if (shipService.deleteShip(id)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
