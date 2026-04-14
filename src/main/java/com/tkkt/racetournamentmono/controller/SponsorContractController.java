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

    @GetMapping("tournament/{tournamentId}")
    public ApiResponse<List<SponsorContractResponse>> getContractsByTournament(
            @PathVariable("tournamentId") Long tournamentId) {
        return ApiResponse.<List<SponsorContractResponse>>builder()
                .code(200)
                .message("Lấy danh sách hợp đồng theo giải đua thành công")
                .result(sponsorContractService.getContractsByTournamentId(tournamentId))
                .build();
    }

    @GetMapping("{contractId}")
    public ApiResponse<SponsorContractResponse> getContractById(@PathVariable("contractId") Long contractId) {
        return ApiResponse.<SponsorContractResponse>builder()
                .code(200)
                .message("Lấy thông tin hợp đồng thành công")
                .result(sponsorContractService.getContractById(contractId))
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

    @PostMapping("update/{contractId}")
    public ApiResponse<SponsorContractResponse> updateContract(
            @PathVariable("contractId") Long contractId,
            @RequestBody UpdateSponsorContractRequest request) {
        return ApiResponse.<SponsorContractResponse>builder()
                .code(200)
                .message("Cập nhật hợp đồng thành công")
                .result(sponsorContractService.updateContract(contractId, request))
                .build();
    }

    @PostMapping("{contractId}/activate")
    public ApiResponse<SponsorContractResponse> activateContract(@PathVariable("contractId") Long contractId) {
        return ApiResponse.<SponsorContractResponse>builder()
                .code(200)
                .message("Kích hoạt hợp đồng thành công")
                .result(sponsorContractService.activateContract(contractId))
                .build();
    }

    @PostMapping("{contractId}/cancel")
    public ApiResponse<SponsorContractResponse> cancelContract(@PathVariable("contractId") Long contractId) {
        return ApiResponse.<SponsorContractResponse>builder()
                .code(200)
                .message("Hủy hợp đồng thành công")
                .result(sponsorContractService.cancelContract(contractId))
                .build();
    }

    @DeleteMapping("{contractId}")
    public ApiResponse<SponsorContractResponse> deleteContract(@PathVariable("contractId") Long contractId) {
        return ApiResponse.<SponsorContractResponse>builder()
                .code(200)
                .message("Xóa hợp đồng thành công")
                .result(sponsorContractService.deleteContract(contractId))
                .build();
    }
}
