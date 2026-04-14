package com.tkkt.racetournamentmono.service;

import com.tkkt.racetournamentmono.dto.request.CreateRaceRequest;
import com.tkkt.racetournamentmono.dto.request.UpdateRaceRequest;
import com.tkkt.racetournamentmono.entity.Race;
import com.tkkt.racetournamentmono.exception.AppException;
import com.tkkt.racetournamentmono.exception.ErrorCode;
import com.tkkt.racetournamentmono.repository.RaceRepository;
import com.tkkt.racetournamentmono.repository.SeasonRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class RaceService {

    private final RaceRepository raceRepository;
    private final SeasonRepository seasonRepository;

    @Transactional(readOnly = true)
    public List<Race> findAllRaceBySeasonId(Long seasonId) {
        return raceRepository.findBySeasonId(seasonId);
    }

    @Transactional(readOnly = true)
    public Page<Race> findAllRaceBySeasonId(Long seasonId, Pageable pageable) {
        return raceRepository.findBySeasonId(seasonId, pageable);
    }

    @Transactional(readOnly = true)
    public Page<Race> findAllRace(Pageable pageable) {
        return raceRepository.findAll(pageable);
    }

    @Transactional
    public Race createRace(CreateRaceRequest createRaceRequest) {
        boolean seasonExists = seasonRepository.existsById(createRaceRequest.getSeasonId());
        if (!seasonExists) {
            throw new AppException(ErrorCode.SEASON_NOT_FOUND);
        }

        Race race = Race.builder()
                .seasonId(createRaceRequest.getSeasonId())
                .raceName(createRaceRequest.getRaceName())
                .description(createRaceRequest.getDescription())
                .location(createRaceRequest.getLocation())
                .date(createRaceRequest.getDate())
                .length(createRaceRequest.getLength())
                .numberOfLaps(createRaceRequest.getNumberOfLaps())
                .build();

        return raceRepository.save(race);
    }

    @Transactional(readOnly = true)
    public Race getRaceById(Long raceId) {
        return raceRepository.findById(raceId)
                .orElseThrow(() -> new AppException(ErrorCode.NOT_FOUND_RACE));
    }

    @Transactional
    public Race updateRace(Long id, UpdateRaceRequest updateRaceRequest) {
        Race race = raceRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.NOT_FOUND_RACE));

        if (updateRaceRequest.getRaceName() != null) {
            race.setRaceName(updateRaceRequest.getRaceName());
        }

        if (updateRaceRequest.getDescription() != null) {
            race.setDescription(updateRaceRequest.getDescription());
        }

        if (updateRaceRequest.getLocation() != null) {
            race.setLocation(updateRaceRequest.getLocation());
        }

        if (updateRaceRequest.getDate() != null) {
            race.setDate(updateRaceRequest.getDate());
        }

        if (updateRaceRequest.getLength() != null) {
            race.setLength(updateRaceRequest.getLength());
        }

        if (updateRaceRequest.getNumberOfLaps() != null) {
            race.setNumberOfLaps(updateRaceRequest.getNumberOfLaps());
        }

        return raceRepository.save(race);
    }

    @Transactional
    public Race deleteRace(Long id) {
        Race race = raceRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.NOT_FOUND_RACE));

        raceRepository.delete(race);
        return race;
    }
}
