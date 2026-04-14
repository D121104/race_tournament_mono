package com.tkkt.racetournamentmono.dto.request;

import com.tkkt.racetournamentmono.common.SponsorContractStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateSponsorContractRequest {

    @NotNull
    private Long sponsorId;

    @NotNull
    private Long tournamentId;

    private Long seasonId;

    private Double contractValue;
    private String startDate;
    private String endDate;
    private String terms;

    /**
     * Danh sách ID các yêu cầu có sẵn để gắn vào hợp đồng
     */
    private List<Long> requirementIds;

    /**
     * Danh sách các yêu cầu mới cần tạo và gắn vào hợp đồng
     */
    private List<NewRequirement> newRequirements;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class NewRequirement {
        private String requirementName;
        private String description;
        private String category;
    }
}
