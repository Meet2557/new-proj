package com.airfranceklm.model;
import jakarta.persistence.*;import lombok.*;
@Entity @Table(name="flight_crew_assignments") @Data @Builder @NoArgsConstructor @AllArgsConstructor public class FlightCrewAssignment { @Id @GeneratedValue(strategy=GenerationType.UUID) private java.util.UUID id; @ManyToOne @JoinColumn(name="flight_id") private Flight flight; @ManyToOne @JoinColumn(name="crew_member_id") private CrewMember crewMember; @Column(name="assignment_role") private String assignmentRole; }
