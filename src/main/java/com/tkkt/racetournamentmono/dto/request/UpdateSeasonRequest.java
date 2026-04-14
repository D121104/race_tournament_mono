package com.tkkt.racetournamentmono.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateSeasonRequest {

    private String seasonName;
    private Integer yearOfOrganization;
    private String description;
}
