package com.tkkt.racetournamentmono.dto.response;

import com.tkkt.racetournamentmono.common.SponsorContractStatus;
import com.tkkt.racetournamentmono.entity.ContractRequirement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SponsorContractResponse {
    private Long id;
    private Long sponsorId;
    private String sponsorName;
    private Long tournamentId;
    private String tournamentName;
    private Long seasonId;
    private String seasonName;
    private Double contractValue;
    private String startDate;
    private String endDate;
    private SponsorContractStatus status;
    private String terms;
    private List<ContractRequirement> requirements;
}
