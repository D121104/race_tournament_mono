package com.tkkt.racetournamentmono.service;

import com.tkkt.racetournamentmono.entity.Racer;
import com.tkkt.racetournamentmono.exception.AppException;
import com.tkkt.racetournamentmono.exception.ErrorCode;
import com.tkkt.racetournamentmono.repository.RacerRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RacerService {
    private RacerRepository racerRepository;

    public Racer getRacerInfoById(Long racerId){
        return racerRepository.findById(racerId)
                .orElseThrow(() -> new AppException(ErrorCode.RACER_NOT_FOUND));
    }
}
