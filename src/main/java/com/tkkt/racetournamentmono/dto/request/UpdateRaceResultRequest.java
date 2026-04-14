package com.tkkt.racetournamentmono.dto.request;

import com.tkkt.racetournamentmono.common.RaceResultStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateRaceResultRequest {
    private String time;
    private String lapsCompleted;
    private String finalPosition;
    private RaceResultStatus status;
    private Double points;
}
