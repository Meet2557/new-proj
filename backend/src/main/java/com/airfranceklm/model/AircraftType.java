package com.airfranceklm.model;
import jakarta.persistence.*;import lombok.*;import java.util.UUID;
@Entity @Table(name="aircraft_types") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class AircraftType { @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id; private String model; private String manufacturer; @Column(name="total_seats") private Integer totalSeats; @Column(name="business_seats") private Integer businessSeats; @Column(name="premium_economy_seats") private Integer premiumEconomySeats; @Column(name="economy_seats") private Integer economySeats; @Column(name="max_range_km") private Integer maxRangeKm; @Column(name="cruise_speed_kmh") private Integer cruiseSpeedKmh; @Column(name="cargo_capacity_kg") private Integer cargoCapacityKg; }
