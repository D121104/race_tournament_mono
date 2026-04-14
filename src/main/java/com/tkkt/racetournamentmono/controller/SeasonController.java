package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.dto.request.CreateSeasonRequest;
import com.tkkt.racetournamentmono.dto.request.UpdateSeasonRequest;
import com.tkkt.racetournamentmono.entity.Season;
import com.tkkt.racetournamentmono.service.SeasonService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/seasons")
public class SeasonController {

    private final SeasonService seasonService;

    @PostMapping("create-season")
    public ApiResponse<Season> createSeason(@Valid @RequestBody CreateSeasonRequest createSeasonRequest) {
        return ApiResponse.<Season>builder()
                .code(201)
                .message("Tạo mùa giải thành công")
                .result(seasonService.createSeason(createSeasonRequest))
                .build();
    }

    @GetMapping("{seasonId}")
    public ApiResponse<Season> getSeasonById(@PathVariable("seasonId") Long seasonId) {
        return ApiResponse.<Season>builder()
                .code(200)
                .message("Lấy thông tin mùa giải theo id thành công")
                .result(seasonService.getSeasonById(seasonId))
                .build();
    }

    @GetMapping("tournament/{tournamentId}/all")
    public ApiResponse<List<Season>> getAllSeasonsByTournamentId(@PathVariable("tournamentId") Long tournamentId) {
        return ApiResponse.<List<Season>>builder()
                .code(200)
                .message("Lấy danh sách mùa giải theo id giải đua thành công")
                .result(seasonService.findAllSeasonByTournamentId(tournamentId))
                .build();
    }

    @GetMapping("tournament/{tournamentId}")
    public ApiResponse<Page<Season>> getAllSeasonsByTournamentId(
            @PathVariable("tournamentId") Long tournamentId,
            @PageableDefault(page = 0, size = 10) Pageable pageable
    ) {
        return ApiResponse.<Page<Season>>builder()
                .code(200)
                .message("Lấy danh sách mùa giải theo id giải đua thành công")
                .result(seasonService.findAllSeasonByTournamentId(pageable, tournamentId))
                .build();
    }

    @PostMapping("update-season/{seasonId}")
    public ApiResponse<Season> updateSeason(
            @PathVariable("seasonId") Long seasonId,
            @RequestBody UpdateSeasonRequest updateSeasonRequest) {
        return ApiResponse.<Season>builder()
                .code(200)
                .message("Cập nhật thông tin mùa giải thành công")
                .result(seasonService.updateSeason(seasonId, updateSeasonRequest))
                .build();
    }

    @DeleteMapping("{seasonId}")
    public ApiResponse<Season> deleteSeasonById(@PathVariable("seasonId") Long seasonId) {
        return ApiResponse.<Season>builder()
                .code(200)
                .message("Xóa mùa giải thành công")
                .result(seasonService.deleteSeason(seasonId))
                .build();
    }
}
