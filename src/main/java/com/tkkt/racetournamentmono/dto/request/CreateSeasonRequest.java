package com.tkkt.racetournamentmono.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateSeasonRequest {

    @NotNull
    private Long tournamentId;

    @NotBlank
    private String seasonName;

    @NotNull
    private Integer yearOfOrganization;

    private String description;
}
