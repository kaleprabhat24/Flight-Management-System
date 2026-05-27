package com.rcoem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rcoem.entity.Flight;

@Repository
public interface FlightRepository
        extends JpaRepository<Flight,Integer> {
	
	List<Flight> findByCarrier(String carrier);
	
	List<Flight> findBySourceAndDestination(String source, String Destination);
	
	List<Flight> findByCostBetween(int min, int max);

}