package com.airfranceklm.model;
import jakarta.persistence.*;import lombok.*;
@Entity @Table(name="flight_prices") @Data @Builder @NoArgsConstructor @AllArgsConstructor public class FlightPrice { @Id @GeneratedValue(strategy=GenerationType.UUID) private java.util.UUID id; @ManyToOne @JoinColumn(name="flight_id") private Flight flight; @Column(name="cabin_class") private String cabinClass; @Column(name="base_price") private java.math.BigDecimal basePrice; @Column(name="current_price") private java.math.BigDecimal currentPrice; private String currency; private java.math.BigDecimal taxes; }
