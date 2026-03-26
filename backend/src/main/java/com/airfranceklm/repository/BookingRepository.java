package com.airfranceklm.repository;
import com.airfranceklm.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface BookingRepository extends JpaRepository<Booking, UUID> {}
