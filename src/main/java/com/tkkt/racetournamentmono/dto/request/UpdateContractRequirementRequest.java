package com.tkkt.racetournamentmono.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateContractRequirementRequest {
    private String requirementName;
    private String description;
    private String category;
}
