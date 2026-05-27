package com.rcoem.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Optional;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.rcoem.entity.Flight;
import com.rcoem.exception.InvalidFlightException;
import com.rcoem.impl.FlightServiceImpl;
import com.rcoem.repository.FlightRepository;

@ExtendWith(MockitoExtension.class)
public class FlightServiceImplTest {

    @Mock
    private FlightRepository repo;

    @InjectMocks
    private FlightServiceImpl service;

    private Flight flight;
    private Flight flight2;

    @BeforeEach
    void setup() {

        flight = new Flight(101, "Indigo", "Nagpur", "Mumbai", 5000);
        flight2 = new Flight(102, "AirIndia", "Delhi", "Pune", 6000);

    }

    // ===== saveFlight Tests =====
    @Test
    void saveFlightTest() {

        when(repo.save(flight)).thenReturn(flight);

        Flight result = service.saveFlight(flight);

        assertEquals(101, result.getCode());
        assertEquals("Indigo", result.getCarrier());
        verify(repo, times(1)).save(flight);

    }

    @Test
    void saveFlightWithNullTest() {

        assertThrows(InvalidFlightException.class, () -> {
            service.saveFlight(null);
        });
        verify(repo, never()).save(any());

    }

    @Test
    void saveFlightWithInvalidCostTest() {

        Flight invalidFlight = new Flight(1, "AirIndia", "Delhi", "Pune", -100);

        assertThrows(InvalidFlightException.class, () -> {
            service.saveFlight(invalidFlight);
        });
        verify(repo, never()).save(any());

    }

    @Test
    void saveFlightWithZeroCostTest() {

        Flight zeroCostFlight = new Flight(1, "AirIndia", "Delhi", "Pune", 0);

        assertThrows(InvalidFlightException.class, () -> {
            service.saveFlight(zeroCostFlight);
        });
        verify(repo, never()).save(any());

    }

    // ===== getFlightById Tests =====
    @Test
    void getFlightByIdTest() {

        when(repo.findById(101)).thenReturn(Optional.of(flight));

        Flight result = service.getFlightById(101);

        assertEquals("Indigo", result.getCarrier());
        assertEquals(101, result.getCode());
        verify(repo, times(1)).findById(101);

    }

    @Test
    void getFlightByIdNotFoundTest() {

        when(repo.findById(999)).thenReturn(Optional.empty());

        assertThrows(InvalidFlightException.class, () -> {
            service.getFlightById(999);
        });
        verify(repo, times(1)).findById(999);

    }

    // ===== getAllFlights Tests =====
    @Test
    void getAllFlightsTest() {

        when(repo.findAll()).thenReturn(Arrays.asList(flight, flight2));

        List<Flight> result = service.getAllFlights();

        assertEquals(2, result.size());
        assertEquals("Indigo", result.get(0).getCarrier());
        verify(repo, times(1)).findAll();

    }

    @Test
    void getAllFlightsEmptyTest() {

        when(repo.findAll()).thenReturn(Collections.emptyList());

        assertThrows(InvalidFlightException.class, () -> {
            service.getAllFlights();
        });
        verify(repo, times(1)).findAll();

    }

    // ===== getFlightByCarrier Tests =====
    @Test
    void getFlightByCarrierTest() {

        when(repo.findByCarrier("Indigo")).thenReturn(Arrays.asList(flight));

        List<Flight> result = service.getFlightByCarrier("Indigo");

        assertEquals(1, result.size());
        assertEquals("Indigo", result.get(0).getCarrier());
        verify(repo, times(1)).findByCarrier("Indigo");

    }

    @Test
    void getFlightByCarrierMultipleTest() {

        Flight flight3 = new Flight(103, "Indigo", "Mumbai", "Delhi", 4500);

        when(repo.findByCarrier("Indigo")).thenReturn(Arrays.asList(flight, flight3));

        List<Flight> result = service.getFlightByCarrier("Indigo");

        assertEquals(2, result.size());
        verify(repo, times(1)).findByCarrier("Indigo");

    }

    @Test
    void getFlightByCarrierNotFoundTest() {

        when(repo.findByCarrier("Unknown")).thenReturn(Collections.emptyList());

        assertThrows(InvalidFlightException.class, () -> {
            service.getFlightByCarrier("Unknown");
        });
        verify(repo, times(1)).findByCarrier("Unknown");

    }

    // ===== getFlightByRoute Tests =====
    @Test
    void getFlightByRouteTest() {

        when(repo.findBySourceAndDestination("Nagpur", "Mumbai"))
                .thenReturn(Arrays.asList(flight));

        List<Flight> result = service.getFlightByRoute("Nagpur", "Mumbai");

        assertEquals(1, result.size());
        assertEquals("Mumbai", result.get(0).getDestination());
        verify(repo, times(1)).findBySourceAndDestination("Nagpur", "Mumbai");

    }

    @Test
    void getFlightByRouteMultipleTest() {

        Flight flight3 = new Flight(103, "Spicejet", "Nagpur", "Mumbai", 4500);

        when(repo.findBySourceAndDestination("Nagpur", "Mumbai"))
                .thenReturn(Arrays.asList(flight, flight3));

        List<Flight> result = service.getFlightByRoute("Nagpur", "Mumbai");

        assertEquals(2, result.size());
        verify(repo, times(1)).findBySourceAndDestination("Nagpur", "Mumbai");

    }

    @Test
    void getFlightByRouteNotFoundTest() {

        when(repo.findBySourceAndDestination("London", "Paris"))
                .thenReturn(Collections.emptyList());

        assertThrows(InvalidFlightException.class, () -> {
            service.getFlightByRoute("London", "Paris");
        });
        verify(repo, times(1)).findBySourceAndDestination("London", "Paris");

    }

    // ===== getFlightByPriceRange Tests =====
    @Test
    void getFlightByPriceRangeTest() {

        when(repo.findByCostBetween(4000, 6000))
                .thenReturn(Arrays.asList(flight, flight2));

        List<Flight> result = service.getFlightByPriceRange(4000, 6000);

        assertEquals(2, result.size());
        verify(repo, times(1)).findByCostBetween(4000, 6000);

    }

    @Test
    void getFlightByPriceRangeSingleTest() {

        when(repo.findByCostBetween(5000, 5000))
                .thenReturn(Arrays.asList(flight));

        List<Flight> result = service.getFlightByPriceRange(5000, 5000);

        assertEquals(1, result.size());
        verify(repo, times(1)).findByCostBetween(5000, 5000);

    }

    @Test
    void getFlightByPriceRangeInvalidTest() {

        assertThrows(InvalidFlightException.class, () -> {
            service.getFlightByPriceRange(6000, 4000);
        });
        verify(repo, never()).findByCostBetween(anyInt(), anyInt());

    }

    @Test
    void getFlightByPriceRangeNotFoundTest() {

        when(repo.findByCostBetween(1000, 2000))
                .thenReturn(Collections.emptyList());

        assertThrows(InvalidFlightException.class, () -> {
            service.getFlightByPriceRange(1000, 2000);
        });
        verify(repo, times(1)).findByCostBetween(1000, 2000);

    }

    // ===== deleteFlight Tests =====
    @Test
    void deleteFlightTest() {

        when(repo.findById(101)).thenReturn(Optional.of(flight));

        service.deleteFlight(101);

        verify(repo, times(1)).findById(101);
        verify(repo, times(1)).delete(flight);

    }

    @Test
    void deleteFlightNotFoundTest() {

        when(repo.findById(999)).thenReturn(Optional.empty());

        assertThrows(InvalidFlightException.class, () -> {
            service.deleteFlight(999);
        });
        verify(repo, times(1)).findById(999);
        verify(repo, never()).delete(any());

    }

}