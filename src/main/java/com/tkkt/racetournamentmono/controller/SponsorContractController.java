package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.dto.request.sponsor_contract.CreateSponsorContractRequest;
import com.tkkt.racetournamentmono.dto.request.sponsor_contract.UpdateSponsorContractRequest;
import com.tkkt.racetournamentmono.dto.response.SponsorContractResponse;
import com.tkkt.racetournamentmono.service.SponsorContractService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/sponsor-contracts")
public class SponsorContractController {

    private final SponsorContractService sponsorContractService;

    @GetMapping
    public ApiResponse<List<SponsorContractResponse>> getAllContracts() {
        return ApiResponse.<List<SponsorContractResponse>>builder()
                .code(200)
                .message("Lấy danh sách hợp đồng thành công")
                .result(sponsorContractService.getAllContracts())
                .build();
    }

    @PostMapping("create")
    public ApiResponse<SponsorContractResponse> createContract(
            @Valid @RequestBody CreateSponsorContractRequest request) {
        return ApiResponse.<SponsorContractResponse>builder()
                .code(201)
                .message("Tạo hợp đồng tài trợ thành công")
                .result(sponsorContractService.createContract(request))
                .build();
    }

}
