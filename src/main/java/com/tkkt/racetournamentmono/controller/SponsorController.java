package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.dto.request.sponsor.CreateSponsorRequest;
import com.tkkt.racetournamentmono.dto.request.sponsor.UpdateSponsorRequest;
import com.tkkt.racetournamentmono.entity.Sponsor;
import com.tkkt.racetournamentmono.service.SponsorService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/sponsors")
public class SponsorController {

    private final SponsorService sponsorService;

    @GetMapping
    public ApiResponse<List<Sponsor>> getAllSponsors() {
        return ApiResponse.<List<Sponsor>>builder()
                .code(200)
                .message("Lấy danh sách nhà tài trợ thành công")
                .result(sponsorService.getAllSponsors())
                .build();
    }

    @PostMapping("create")
    public ApiResponse<Sponsor> createSponsor(@Valid @RequestBody CreateSponsorRequest request) {
        return ApiResponse.<Sponsor>builder()
                .code(201)
                .message("Tạo nhà tài trợ thành công")
                .result(sponsorService.createSponsor(request))
                .build();
    }
}
