package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.entity.Race;
import com.tkkt.racetournamentmono.service.RaceService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/races/")
public class RaceController {

    private final RaceService raceService;

    @GetMapping("seasons/{seasonId}/all")
    public ApiResponse<List<Race>> getAllRaceBySeasonId(@PathVariable("seasonId") Long seasonId) {
        return ApiResponse.<List<Race>>builder()
                .code(200)
                .message("Lấy thông tin giải đua theo mùa giải thành công")
                .result(raceService.findAllRaceBySeasonId(seasonId))
                .build();
    }
}
