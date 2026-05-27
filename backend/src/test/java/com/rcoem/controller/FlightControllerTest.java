package com.rcoem.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rcoem.entity.Flight;
import com.rcoem.exception.InvalidFlightException;
import com.rcoem.service.FlightService;

@WebMvcTest(FlightController.class)
@ActiveProfiles("test")
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.datasource.driverClassName=org.h2.Driver",
    "spring.datasource.username=sa",
    "spring.datasource.password=",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class FlightControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FlightService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Flight flight;
    private Flight flight2;

    @BeforeEach
    void setup() {

        flight = new Flight(101, "Indigo", "Nagpur", "Mumbai", 5000);
        flight2 = new Flight(102, "AirIndia", "Delhi", "Pune", 6000);

    }

    // ===== POST - Add Flight Tests =====
    @Test
    void addFlightTest() throws Exception {

        when(service.saveFlight(any(Flight.class))).thenReturn(flight);

        mockMvc.perform(

                post("/flight")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(flight))

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(101))
                .andExpect(jsonPath("$.carrier").value("Indigo"))
                .andExpect(jsonPath("$.source").value("Nagpur"))
                .andExpect(jsonPath("$.destination").value("Mumbai"))
                .andExpect(jsonPath("$.cost").value(5000));

    }

    @Test
    void addFlightInvalidCostTest() throws Exception {

        Flight invalidFlight = new Flight(1, "AirIndia", "Delhi", "Pune", -100);

        when(service.saveFlight(any(Flight.class)))
                .thenThrow(new InvalidFlightException("Flight cost must be greater than zero"));

        mockMvc.perform(

                post("/flight")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidFlight))

        )
                .andExpect(status().isInternalServerError());

    }

    // ===== GET - Get All Flights Tests =====
    @Test
    void getFlightsTest() throws Exception {

        when(service.getAllFlights()).thenReturn(Arrays.asList(flight, flight2));

        mockMvc.perform(

                get("/flight")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value(101))
                .andExpect(jsonPath("$[0].carrier").value("Indigo"))
                .andExpect(jsonPath("$[1].code").value(102))
                .andExpect(jsonPath("$[1].carrier").value("AirIndia"));

    }

    @Test
    void getFlightsEmptyTest() throws Exception {

        when(service.getAllFlights())
                .thenThrow(new InvalidFlightException("No flights available"));

        mockMvc.perform(

                get("/flight")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isInternalServerError());

    }

    // ===== GET - Get Flight By ID Tests =====
    @Test
    void getFlightByIdTest() throws Exception {

        when(service.getFlightById(101)).thenReturn(flight);

        mockMvc.perform(

                get("/flight/101")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(101))
                .andExpect(jsonPath("$.carrier").value("Indigo"));

    }

    @Test
    void getFlightByIdNotFoundTest() throws Exception {

        when(service.getFlightById(999))
                .thenThrow(new InvalidFlightException("Flight not found with code : 999"));

        mockMvc.perform(

                get("/flight/999")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isInternalServerError());

    }

    // ===== GET - Get Flight By Carrier Tests =====
    @Test
    void getFlightByCarrierTest() throws Exception {

        when(service.getFlightByCarrier("Indigo")).thenReturn(Arrays.asList(flight));

        mockMvc.perform(

                get("/flight/carrier/Indigo")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value(101))
                .andExpect(jsonPath("$[0].carrier").value("Indigo"));

    }

    @Test
    void getFlightByCarrierMultipleTest() throws Exception {

        Flight flight3 = new Flight(103, "Indigo", "Mumbai", "Delhi", 4500);

        when(service.getFlightByCarrier("Indigo"))
                .thenReturn(Arrays.asList(flight, flight3));

        mockMvc.perform(

                get("/flight/carrier/Indigo")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value(101))
                .andExpect(jsonPath("$[1].code").value(103));

    }

    @Test
    void getFlightByCarrierNotFoundTest() throws Exception {

        when(service.getFlightByCarrier("Unknown"))
                .thenThrow(new InvalidFlightException("No flights found for carrier : Unknown"));

        mockMvc.perform(

                get("/flight/carrier/Unknown")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isInternalServerError());

    }

    // ===== GET - Get Flight By Route Tests =====
    @Test
    void getFlightByRouteTest() throws Exception {

        when(service.getFlightByRoute("Nagpur", "Mumbai"))
                .thenReturn(Arrays.asList(flight));

        mockMvc.perform(

                get("/flight/route")
                        .param("source", "Nagpur")
                        .param("destination", "Mumbai")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value(101))
                .andExpect(jsonPath("$[0].source").value("Nagpur"))
                .andExpect(jsonPath("$[0].destination").value("Mumbai"));

    }

    @Test
    void getFlightByRouteMultipleTest() throws Exception {

        Flight flight3 = new Flight(103, "Spicejet", "Nagpur", "Mumbai", 4500);

        when(service.getFlightByRoute("Nagpur", "Mumbai"))
                .thenReturn(Arrays.asList(flight, flight3));

        mockMvc.perform(

                get("/flight/route")
                        .param("source", "Nagpur")
                        .param("destination", "Mumbai")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].carrier").value("Indigo"))
                .andExpect(jsonPath("$[1].carrier").value("Spicejet"));

    }

    @Test
    void getFlightByRouteNotFoundTest() throws Exception {

        when(service.getFlightByRoute("London", "Paris"))
                .thenThrow(new InvalidFlightException("No flights available between London and Paris"));

        mockMvc.perform(

                get("/flight/route")
                        .param("source", "London")
                        .param("destination", "Paris")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isInternalServerError());

    }

    // ===== GET - Get Flight By Price Range Tests =====
    @Test
    void getFlightByPriceRangeTest() throws Exception {

        when(service.getFlightByPriceRange(4000, 6000))
                .thenReturn(Arrays.asList(flight, flight2));

        mockMvc.perform(

                get("/flight/price")
                        .param("minPrice", "4000")
                        .param("maxPrice", "6000")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value(101))
                .andExpect(jsonPath("$[1].code").value(102));

    }

    @Test
    void getFlightByPriceRangeSingleTest() throws Exception {

        when(service.getFlightByPriceRange(5000, 5000))
                .thenReturn(Arrays.asList(flight));

        mockMvc.perform(

                get("/flight/price")
                        .param("minPrice", "5000")
                        .param("maxPrice", "5000")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cost").value(5000));

    }

    @Test
    void getFlightByPriceRangeInvalidTest() throws Exception {

        when(service.getFlightByPriceRange(6000, 4000))
                .thenThrow(new InvalidFlightException("Minimum price cannot be greater than maximum price"));

        mockMvc.perform(

                get("/flight/price")
                        .param("minPrice", "6000")
                        .param("maxPrice", "4000")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isInternalServerError());

    }

    @Test
    void getFlightByPriceRangeNotFoundTest() throws Exception {

        when(service.getFlightByPriceRange(1000, 2000))
                .thenThrow(new InvalidFlightException("No flights found in given price range"));

        mockMvc.perform(

                get("/flight/price")
                        .param("minPrice", "1000")
                        .param("maxPrice", "2000")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isInternalServerError());

    }

    // ===== DELETE - Delete Flight Tests =====
    @Test
    void deleteFlightTest() throws Exception {

        doNothing().when(service).deleteFlight(101);

        mockMvc.perform(

                delete("/flight/101")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value("Flight Deleted Successfully"));

    }

    @Test
    void deleteFlightNotFoundTest() throws Exception {

        doThrow(new InvalidFlightException("Flight not found with code : 999"))
                .when(service).deleteFlight(999);

        mockMvc.perform(

                delete("/flight/999")
                        .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isInternalServerError());

    }

}