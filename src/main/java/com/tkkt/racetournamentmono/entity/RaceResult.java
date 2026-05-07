package com.tkkt.racetournamentmono.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tkkt.racetournamentmono.common.RaceResultStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tbl_race_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RaceResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "race_id", nullable = false)
    @JsonIgnore
    private Race race;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "racer_id", nullable = false)
    @JsonIgnore
    private Racer racer;

    @Column(name = "time")
    private String time;

    @Column(name = "laps_completed")
    private String lapsCompleted;

    @Column(name = "final_position")
    private String finalPosition;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private RaceResultStatus status;

    @Column(name = "points")
    private double points;
}
