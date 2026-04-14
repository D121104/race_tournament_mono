package com.tkkt.racetournamentmono.dto.request.sponsor_contract;

import com.tkkt.racetournamentmono.common.SponsorContractStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateSponsorContractRequest {
    private Double contractValue;
    private String startDate;
    private String endDate;
    private SponsorContractStatus status;
    private String terms;

    /**
     * Danh sách ID các yêu cầu để cập nhật (replace toàn bộ)
     */
    private List<Long> requirementIds;

    /**
     * Danh sách các yêu cầu mới cần tạo và gắn vào hợp đồng
     */
    private List<CreateSponsorContractRequest.NewRequirement> newRequirements;
}
