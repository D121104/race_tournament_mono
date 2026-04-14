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

    @GetMapping("{requirementId}")
    public ApiResponse<ContractRequirement> getRequirementById(
            @PathVariable("requirementId") Long requirementId) {
        return ApiResponse.<ContractRequirement>builder()
                .code(200)
                .message("Lấy thông tin yêu cầu hợp đồng thành công")
                .result(contractRequirementService.getRequirementById(requirementId))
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

    @PostMapping("update/{requirementId}")
    public ApiResponse<ContractRequirement> updateRequirement(
            @PathVariable("requirementId") Long requirementId,
            @RequestBody UpdateContractRequirementRequest request) {
        return ApiResponse.<ContractRequirement>builder()
                .code(200)
                .message("Cập nhật yêu cầu hợp đồng thành công")
                .result(contractRequirementService.updateRequirement(requirementId, request))
                .build();
    }

    @DeleteMapping("{requirementId}")
    public ApiResponse<ContractRequirement> deleteRequirement(
            @PathVariable("requirementId") Long requirementId) {
        return ApiResponse.<ContractRequirement>builder()
                .code(200)
                .message("Xóa yêu cầu hợp đồng thành công")
                .result(contractRequirementService.deleteRequirement(requirementId))
                .build();
    }
}
