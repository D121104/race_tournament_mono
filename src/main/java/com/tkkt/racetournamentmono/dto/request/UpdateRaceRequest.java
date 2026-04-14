package com.tkkt.racetournamentmono.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateRaceRequest {

    private String raceName;
    private String description;
    private String location;
    private String date;
    private Double length;
    private Integer numberOfLaps;
}
