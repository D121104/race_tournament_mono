package com.tkkt.racetournamentmono.controller;

import com.tkkt.racetournamentmono.dto.ApiResponse;
import com.tkkt.racetournamentmono.dto.request.race_result.BatchUpdateRaceResultItem;
import com.tkkt.racetournamentmono.dto.request.race_result.UpdateRaceResultRequest;
import com.tkkt.racetournamentmono.dto.response.RaceResultResponse;
import com.tkkt.racetournamentmono.entity.RaceResult;
import com.tkkt.racetournamentmono.service.RaceResultService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
@RequestMapping("/api/race-results/")
public class RaceResultController {

    private final RaceResultService raceResultService;

    @GetMapping("race/{raceId}")
    public ApiResponse<List<RaceResultResponse>> getRaceResultsByRaceId(@PathVariable("raceId") Long raceId) {
        return ApiResponse.<List<RaceResultResponse>>builder()
                .code(200)
                .message("Lấy kết quả chặng đua thành công")
                .result(raceResultService.findAllByRaceId(raceId))
                .build();
    }

    @PostMapping("update/{resultId}")
    public ApiResponse<RaceResult> updateRaceResult(
            @PathVariable("resultId") Long resultId,
            @RequestBody UpdateRaceResultRequest request) {
        return ApiResponse.<RaceResult>builder()
                .code(200)
                .message("Cập nhật kết quả thành công")
                .result(raceResultService.updateResult(resultId, request))
                .build();
    }

    @PostMapping("race/{raceId}/batch-update")
    public ApiResponse<List<RaceResult>> batchUpdateRaceResults(
            @PathVariable("raceId") Long raceId,
            @RequestBody List<BatchUpdateRaceResultItem> items) {

        List<Long> resultIds = items.stream()
                .map(BatchUpdateRaceResultItem::getResultId)
                .collect(Collectors.toList());

        List<UpdateRaceResultRequest> requests = items.stream()
                .map(item -> {
                    UpdateRaceResultRequest req = new UpdateRaceResultRequest();
                    req.setTime(item.getTime());
                    req.setLapsCompleted(item.getLapsCompleted());
                    req.setFinalPosition(item.getFinalPosition());
                    req.setStatus(item.getStatus());
                    req.setPoints(item.getPoints());
                    return req;
                })
                .collect(Collectors.toList());

        return ApiResponse.<List<RaceResult>>builder()
                .code(200)
                .message("Cập nhật hàng loạt kết quả thành công")
                .result(raceResultService.batchUpdateResults(raceId, requests, resultIds))
                .build();
    }
}
