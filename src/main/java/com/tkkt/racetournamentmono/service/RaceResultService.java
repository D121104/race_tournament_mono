package com.tkkt.racetournamentmono.service;

import com.tkkt.racetournamentmono.dto.request.race_result.UpdateRaceResultRequest;
import com.tkkt.racetournamentmono.dto.response.RaceResultResponse;
import com.tkkt.racetournamentmono.entity.RaceResult;
import com.tkkt.racetournamentmono.entity.Racer;
import com.tkkt.racetournamentmono.exception.AppException;
import com.tkkt.racetournamentmono.exception.ErrorCode;
import com.tkkt.racetournamentmono.repository.RaceResultRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class RaceResultService {
    private RaceResultRepository raceResultRepository;
    private RacerService racerService;

    @Transactional(readOnly = true)
    public List<RaceResultResponse> findAllByRaceId(Long raceId) {
        List<RaceResult> raceResults = raceResultRepository.findAllByRaceId(raceId);
        List<RaceResultResponse> raceResultResponses = new ArrayList<>();
        for (RaceResult result : raceResults){
            Racer racer = racerService.getRacerInfoById(result.getRacerId());
            RaceResultResponse raceResultResponse = RaceResultResponse.builder()
                    .id(result.getId())
                    .racer(racer)
                    .time(result.getTime())
                    .lapsCompleted(result.getLapsCompleted())
                    .finalPosition(result.getFinalPosition())
                    .status(result.getStatus())
                    .points(result.getPoints())
                    .build();

            raceResultResponses.add(raceResultResponse);
        }

        return raceResultResponses;
    }

    @Transactional
    public RaceResult updateResult(Long resultId, UpdateRaceResultRequest request) {
        RaceResult result = raceResultRepository.findById(resultId)
                .orElseThrow(() -> new AppException(ErrorCode.RACE_RESULT_NOT_FOUND));

        if (request.getTime() != null) {
            result.setTime(request.getTime());
        }
        if (request.getLapsCompleted() != null) {
            result.setLapsCompleted(request.getLapsCompleted());
        }
        if (request.getFinalPosition() != null) {
            result.setFinalPosition(request.getFinalPosition());
        }
        if (request.getStatus() != null) {
            result.setStatus(request.getStatus());
        }
        if (request.getPoints() != null) {
            result.setPoints(request.getPoints());
        }

        return raceResultRepository.save(result);
    }

    @Transactional
    public List<RaceResult> batchUpdateResults(Long raceId, List<UpdateRaceResultRequest> requests, List<Long> resultIds) {
        List<RaceResult> updatedResults = new ArrayList<>();

        for (int i = 0; i < resultIds.size(); i++) {
            Long resultId = resultIds.get(i);
            UpdateRaceResultRequest request = requests.get(i);

            RaceResult result = raceResultRepository.findById(resultId)
                    .orElseThrow(() -> new AppException(ErrorCode.RACE_RESULT_NOT_FOUND));

            if (!result.getRaceId().equals(raceId)) {
                throw new AppException(ErrorCode.RACE_RESULT_NOT_FOUND);
            }

            if (request.getTime() != null) {
                result.setTime(request.getTime());
            }
            if (request.getLapsCompleted() != null) {
                result.setLapsCompleted(request.getLapsCompleted());
            }
            if (request.getFinalPosition() != null) {
                result.setFinalPosition(request.getFinalPosition());
            }
            if (request.getStatus() != null) {
                result.setStatus(request.getStatus());
            }
            if (request.getPoints() != null) {
                result.setPoints(request.getPoints());
            }

            updatedResults.add(result);
        }

        return raceResultRepository.saveAll(updatedResults);
    }

    @Transactional
    public List<RaceResult> updateRaceResult(List<RaceResult> raceResults) {
        return raceResultRepository.saveAll(raceResults);
    }
}
