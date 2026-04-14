package com.tkkt.racetournamentmono.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tbl_racers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Racer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @Column(name = "racer_name", nullable = false)
    private String racerName;

    @Column(name = "gender")
    private String gender;

    @Column(name = "date_of_birth")
    private String dateOfBirth;

    @Column(name = "nationality")
    private String nationality;
}
