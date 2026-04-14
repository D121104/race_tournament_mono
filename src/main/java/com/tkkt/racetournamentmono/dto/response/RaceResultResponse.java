package com.tkkt.racetournamentmono.dto.response;

import com.tkkt.racetournamentmono.common.RaceResultStatus;
import com.tkkt.racetournamentmono.entity.Race;
import com.tkkt.racetournamentmono.entity.Racer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RaceResultResponse {
    private Long id;
    private Racer racer;
    private String time;
    private String lapsCompleted;
    private String finalPosition;
    @Enumerated(EnumType.STRING)
    private RaceResultStatus status;
    private double points;
}
