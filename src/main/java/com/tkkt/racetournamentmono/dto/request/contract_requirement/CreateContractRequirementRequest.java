package com.tkkt.racetournamentmono.dto.request.contract_requirement;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateContractRequirementRequest {

    @NotBlank
    private String requirementName;

    private String description;
    private String category;
}
