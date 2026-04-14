package com.tkkt.racetournamentmono.entity;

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

    @Column(name = "race_id", updatable = false, nullable = false)
    private Long raceId;

    @Column(name = "racer_id", nullable = false)
    private Long racerId;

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
