package com.rcoem.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rcoem.entity.Flight;
import com.rcoem.exception.InvalidFlightException;
import com.rcoem.repository.FlightRepository;
import com.rcoem.service.FlightService;

@Service
public class FlightServiceImpl
                implements FlightService {

        @Autowired
        private FlightRepository repo;

        @Override
        public Flight saveFlight(
                        Flight flight) {

                if (flight == null) {

                        throw new InvalidFlightException(
                                        "Flight object cannot be null");
                }

                if (flight.getCost() <= 0) {

                        throw new InvalidFlightException(
                                        "Flight cost must be greater than zero");
                }

                return repo.save(flight);
        }

        @Override
        public List<Flight> getAllFlights() {

                List<Flight> flights = repo.findAll();

                if (flights.isEmpty()) {

                        throw new InvalidFlightException(
                                        "No flights available");
                }

                return flights;
        }

        @Override
        public Flight getFlightById(
                        int code) {

                return repo.findById(code)
                                .orElseThrow(() -> new InvalidFlightException(
                                                "Flight not found with code : "
                                                                + code));
        }

        @Override
        public List<Flight> getFlightByCarrier(
                        String carrier) {

                List<Flight> flights = repo.findByCarrier(carrier);

                if (flights.isEmpty()) {

                        throw new InvalidFlightException(
                                        "No flights found for carrier : "
                                                        + carrier);
                }

                return flights;
        }

        @Override
        public List<Flight> getFlightByRoute(
                        String source,
                        String destination) {

                List<Flight> flights = repo.findBySourceAndDestination(
                                source,
                                destination);

                if (flights.isEmpty()) {

                        throw new InvalidFlightException(
                                        "No flights available between "
                                                        + source
                                                        + " and "
                                                        + destination);
                }

                return flights;
        }

        @Override
        public List<Flight> getFlightByPriceRange(
                        int minPrice,
                        int maxPrice) {

                if (minPrice > maxPrice) {

                        throw new InvalidFlightException(
                                        "Minimum price cannot be greater than maximum price");
                }

                List<Flight> flights = repo.findByCostBetween(
                                minPrice,
                                maxPrice);

                if (flights.isEmpty()) {

                        throw new InvalidFlightException(
                                        "No flights found in given price range");
                }

                return flights;
        }

        @Override
        public void deleteFlight(
                        int code) {

                Flight flight = repo.findById(code)
                                .orElseThrow(() -> new InvalidFlightException(
                                                "Flight not found with code : "
                                                                + code));

                repo.delete(flight);
        }

}