package com.rcoem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rcoem.entity.Flight;
import com.rcoem.service.FlightService;

@RestController
@RequestMapping("/flight")
@CrossOrigin(origins = "http://localhost:5173")
public class FlightController {

    @Autowired
    private FlightService service;

    // Add Flight
    @PostMapping
    public Flight addFlight(
            @RequestBody Flight flight) {

        return service.saveFlight(flight);
    }

    // Get All Flights
    @GetMapping
    public List<Flight> getFlights() {

        return service.getAllFlights();
    }

    // Get Flight By ID
    @GetMapping("/{code}")
    public Flight getFlightById(
            @PathVariable int code) {

        return service.getFlightById(code);
    }

    // Get Flights By Carrier
    @GetMapping("/carrier/{carrier}")
    public List<Flight> getFlightByCarrier(
            @PathVariable String carrier) {

        return service.getFlightByCarrier(
                carrier);
    }

    // Get Flights By Route
    @GetMapping("/route")
    public List<Flight> getFlightByRoute(

            @RequestParam String source,

            @RequestParam String destination) {

        return service.getFlightByRoute(
                source,
                destination);
    }

    // Get Flights By Price Range
    @GetMapping("/price")
    public List<Flight> getFlightByPriceRange(

            @RequestParam int minPrice,

            @RequestParam int maxPrice) {

        return service.getFlightByPriceRange(
                minPrice,
                maxPrice);
    }

    // Delete Flight
    @DeleteMapping("/{code}")
    public String deleteFlight(
            @PathVariable int code) {

        service.deleteFlight(code);

        return "Flight Deleted Successfully";
    }

}