package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.dto.request.CreateRaceRequest;
import com.tkkt.racetournamentmono.dto.request.UpdateRaceRequest;
import com.tkkt.racetournamentmono.entity.Race;
import com.tkkt.racetournamentmono.service.RaceService;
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
@RequestMapping("/api/races/")
public class RaceController {

    private final RaceService raceService;

    @GetMapping("")
    public ApiResponse<Page<Race>> getAllRace(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ApiResponse.<Page<Race>>builder()
                .code(200)
                .message("Lấy thông tin giải đua thành công")
                .result(raceService.findAllRace(pageable))
                .build();
    }

    @GetMapping("seasons/{seasonId}/all")
    public ApiResponse<List<Race>> getAllRaceBySeasonId(@PathVariable("seasonId") Long seasonId) {
        return ApiResponse.<List<Race>>builder()
                .code(200)
                .message("Lấy thông tin giải đua theo mùa giải thành công")
                .result(raceService.findAllRaceBySeasonId(seasonId))
                .build();
    }

    @GetMapping("seasons/{seasonId}")
    public ApiResponse<Page<Race>> getAllRaceBySeasonId(
            @PathVariable("seasonId") Long seasonId,
            @PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ApiResponse.<Page<Race>>builder()
                .code(200)
                .message("Lấy thông tin giải đua theo mùa giải thành công")
                .result(raceService.findAllRaceBySeasonId(seasonId, pageable))
                .build();
    }

    @GetMapping("{raceId}")
    public ApiResponse<Race> getRaceById(@PathVariable("raceId") Long raceId) {
        return ApiResponse.<Race>builder()
                .code(200)
                .message("Lấy thông tin chặng đua thành công")
                .result(raceService.getRaceById(raceId))
                .build();
    }

    @PostMapping("create-race")
    public ApiResponse<Race> createRace(@Valid @RequestBody CreateRaceRequest createRaceRequest) {
        return ApiResponse.<Race>builder()
                .code(201)
                .message("Tạo chặng đua thành công")
                .result(raceService.createRace(createRaceRequest))
                .build();
    }

    @PostMapping("update-race/{raceId}")
    public ApiResponse<Race> updateRace(
            @PathVariable("raceId") Long raceId,
            @RequestBody UpdateRaceRequest updateRaceRequest) {
        return ApiResponse.<Race>builder()
                .code(200)
                .message("Cập nhật chặng đua thành công")
                .result(raceService.updateRace(raceId, updateRaceRequest))
                .build();
    }

    @DeleteMapping("delete-race/{raceId}")
    public ApiResponse<Race> deleteRace(@PathVariable("raceId") Long raceId) {
        return ApiResponse.<Race>builder()
                .code(200)
                .message("Xóa chặng đua thành công")
                .result(raceService.deleteRace(raceId))
                .build();
    }
}
