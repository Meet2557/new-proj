package com.airfranceklm.model;
import jakarta.persistence.*;import lombok.*;
@Entity @Table(name="booking_flights") @Data @Builder @NoArgsConstructor @AllArgsConstructor public class BookingFlight { @Id @GeneratedValue(strategy=GenerationType.UUID) private java.util.UUID id; @ManyToOne @JoinColumn(name="booking_id") private Booking booking; @ManyToOne @JoinColumn(name="flight_id") private Flight flight; @Column(name="trip_type") private String tripType; @Column(name="sequence_number") private Integer sequenceNumber; }
