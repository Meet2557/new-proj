package com.airfranceklm.repository;
import com.airfranceklm.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface FlightRepository extends JpaRepository<Flight, UUID> {}
