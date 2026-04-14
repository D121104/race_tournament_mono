package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.entity.Season;
import com.tkkt.racetournamentmono.service.SeasonService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/seasons")
public class SeasonController {

    private final SeasonService seasonService;

    @GetMapping("tournament/{tournamentId}/all")
    public ApiResponse<List<Season>> getAllSeasonsByTournamentId(@PathVariable("tournamentId") Long tournamentId) {
        return ApiResponse.<List<Season>>builder()
                .code(200)
                .message("Lấy danh sách mùa giải theo id giải đua thành công")
                .result(seasonService.findAllSeasonByTournamentId(tournamentId))
                .build();
    }

}
