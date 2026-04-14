package com.tkkt.racetournamentmono.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateRaceRequest {

    @NotNull
    private Long seasonId;

    @NotBlank
    private String raceName;

    private String description;

    @NotBlank
    private String location;

    @NotBlank
    private String date;

    @NotNull
    private Double length;

    @NotNull
    private Integer numberOfLaps;
}
