package com.tkkt.racetournamentmono.dto.request.sponsor;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateSponsorRequest {

    @NotBlank
    private String sponsorName;

    private String industry;
    private String contactEmail;
    private String contactPhone;
}
