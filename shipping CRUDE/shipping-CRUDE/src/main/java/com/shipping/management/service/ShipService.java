package com.shipping.management.service;


import com.shipping.management.model.Ship;
import com.shipping.management.repository.ShipRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShipService {



    private final ShipRepository shipRepository;

    public ShipService(ShipRepository shipRepository) {

        this.shipRepository = shipRepository;
    }


                // Get all ships
    public List<Ship> getAllShips() {

        return shipRepository.findAll();
    }

            // Get ship by ID
    public Optional<Ship> getShipById(int id) {

        return shipRepository.findById(id);
    }

                // Add new ship
    public Ship addShip(Ship ship) {


        return shipRepository.save(ship);
    }

                    // Update ship
    public Optional<Ship> updateShip(int id, Ship shipDetails) {

         return shipRepository.findById(id).map(ship -> {
            ship.setName(shipDetails.getName());


            return shipRepository.save(ship);
        });
    }

                // Delete ship
        public boolean deleteShip(int id) {

        if (shipRepository.existsById(id)) {
            shipRepository.deleteById(id);


            return true;
        }
        return false;
    }
}