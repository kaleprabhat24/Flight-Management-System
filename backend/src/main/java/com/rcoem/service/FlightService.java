package com.rcoem.service;

import java.util.List;

import com.rcoem.entity.Flight;

public interface FlightService {

    Flight saveFlight(Flight flight);

    List<Flight> getAllFlights();

    Flight getFlightById(int code);
    
    List<Flight> getFlightByCarrier(String carrier);
    
    List<Flight> getFlightByRoute(String source, String Destination);
    
    List<Flight> getFlightByPriceRange(int minPrice, int maxPrice);

    void deleteFlight(int code);
}