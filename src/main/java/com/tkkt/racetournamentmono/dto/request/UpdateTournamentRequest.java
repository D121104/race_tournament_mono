package com.tkkt.racetournamentmono.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateTournamentRequest {

    private String tournamentName;
    private String description;
}
