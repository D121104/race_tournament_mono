package com.tkkt.racetournamentmono.dto.request.sponsor;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateSponsorRequest {
    private String sponsorName;
    private String industry;
    private String contactEmail;
    private String contactPhone;
}
