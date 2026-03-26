package com.airfranceklm.repository;
import com.airfranceklm.model.CargoShipment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface CargoShipmentRepository extends JpaRepository<CargoShipment, UUID> {}
