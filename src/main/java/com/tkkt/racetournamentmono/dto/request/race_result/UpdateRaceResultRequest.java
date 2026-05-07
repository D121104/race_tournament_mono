package com.tkkt.racetournamentmono.dto.request.race_result;

import com.tkkt.racetournamentmono.common.RaceResultStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateRaceResultRequest {
    private Long id;
    private String time;
    private String lapsCompleted;
    private String finalPosition;
    private RaceResultStatus status;
    private Double points;
}
