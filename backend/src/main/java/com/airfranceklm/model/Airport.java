package com.airfranceklm.model;
import jakarta.persistence.*;import lombok.*;import java.util.UUID;
@Entity @Table(name="airports") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Airport { @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id; @Column(name="iata_code") private String iataCode; @Column(name="icao_code") private String icaoCode; private String name; private String city; private String country; @Column(name="country_code") private String countryCode; private String timezone; private Double latitude; private Double longitude; @Column(name="terminal_count") private Integer terminalCount; @Column(name="is_hub") private Boolean isHub; }
