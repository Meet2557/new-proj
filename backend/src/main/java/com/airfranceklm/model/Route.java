package com.airfranceklm.model;
import jakarta.persistence.*;import lombok.*;import java.util.UUID;
@Entity @Table(name="routes") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Route { @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id; @ManyToOne @JoinColumn(name="origin_airport_id") private Airport originAirport; @ManyToOne @JoinColumn(name="destination_airport_id") private Airport destinationAirport; @Column(name="distance_km") private Integer distanceKm; @Column(name="estimated_duration_minutes") private Integer estimatedDurationMinutes; @Column(name="is_active") private Boolean isActive; }
