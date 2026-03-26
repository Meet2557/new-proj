package com.airfranceklm.model;
import jakarta.persistence.*;import lombok.*;import java.math.BigDecimal;import java.time.LocalDateTime;import java.util.UUID;
@Entity @Table(name="bookings") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Booking { @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id; @Column(name="booking_reference") private String bookingReference; @ManyToOne @JoinColumn(name="user_id") private User user; @Column(name="booking_status") private String bookingStatus; @Column(name="total_amount") private BigDecimal totalAmount; private String currency; @Column(name="payment_status") private String paymentStatus; @Column(name="booking_date") private LocalDateTime bookingDate; }
