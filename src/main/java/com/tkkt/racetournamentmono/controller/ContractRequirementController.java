package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.dto.request.contract_requirement.CreateContractRequirementRequest;
import com.tkkt.racetournamentmono.dto.request.contract_requirement.UpdateContractRequirementRequest;
import com.tkkt.racetournamentmono.entity.ContractRequirement;
import com.tkkt.racetournamentmono.service.ContractRequirementService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/contract-requirements")
public class ContractRequirementController {

    private final ContractRequirementService contractRequirementService;

    @GetMapping
    public ApiResponse<List<ContractRequirement>> getAllRequirements() {
        return ApiResponse.<List<ContractRequirement>>builder()
                .code(200)
                .message("Lấy danh sách yêu cầu hợp đồng thành công")
                .result(contractRequirementService.getAllRequirements())
                .build();
    }


    @PostMapping("create")
    public ApiResponse<ContractRequirement> createRequirement(
            @Valid @RequestBody CreateContractRequirementRequest request) {
        return ApiResponse.<ContractRequirement>builder()
                .code(201)
                .message("Tạo yêu cầu hợp đồng thành công")
                .result(contractRequirementService.createRequirement(request))
                .build();
    }

}
