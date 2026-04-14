package com.tkkt.racetournamentmono.service;

import com.tkkt.racetournamentmono.dto.request.CreateSeasonRequest;
import com.tkkt.racetournamentmono.dto.request.UpdateSeasonRequest;
import com.tkkt.racetournamentmono.entity.Season;
import com.tkkt.racetournamentmono.exception.AppException;
import com.tkkt.racetournamentmono.exception.ErrorCode;
import com.tkkt.racetournamentmono.repository.SeasonRepository;
import com.tkkt.racetournamentmono.repository.TournamentRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class SeasonService {

    private final SeasonRepository seasonRepository;
    private final TournamentRepository tournamentRepository;

    @Transactional(readOnly = true)
    public List<Season> findAllSeasonByTournamentId(Long tournamentId) {
        return seasonRepository.findByTournamentId(tournamentId);
    }

    @Transactional(readOnly = true)
    public Page<Season> findAllSeasonByTournamentId(Pageable pageable, Long tournamentId) {
        return seasonRepository.findByTournamentId(tournamentId, pageable);
    }

    @Transactional(readOnly = true)
    public Season getSeasonById(Long seasonId) {
        return seasonRepository.findById(seasonId)
                .orElseThrow(() -> new AppException(ErrorCode.SEASON_NOT_FOUND));
    }

    @Transactional
    public Season createSeason(CreateSeasonRequest createSeasonRequest) {
        boolean tournamentExists = tournamentRepository.existsById(createSeasonRequest.getTournamentId());
        if (!tournamentExists) {
            throw new AppException(ErrorCode.TOURNAMENT_NOT_FOUND);
        }

        Season season = Season.builder()
                .tournamentId(createSeasonRequest.getTournamentId())
                .seasonName(createSeasonRequest.getSeasonName())
                .yearOfOrganization(createSeasonRequest.getYearOfOrganization())
                .description(createSeasonRequest.getDescription())
                .build();

        return seasonRepository.save(season);
    }

    @Transactional
    public Season updateSeason(Long seasonId, UpdateSeasonRequest updateSeasonRequest) {
        Season season = seasonRepository.findById(seasonId)
                .orElseThrow(() -> new AppException(ErrorCode.SEASON_NOT_FOUND));

        if (updateSeasonRequest.getSeasonName() != null) {
            season.setSeasonName(updateSeasonRequest.getSeasonName());
        }

        if (updateSeasonRequest.getYearOfOrganization() != null) {
            season.setYearOfOrganization(updateSeasonRequest.getYearOfOrganization());
        }

        if (updateSeasonRequest.getDescription() != null) {
            season.setDescription(updateSeasonRequest.getDescription());
        }

        return seasonRepository.save(season);
    }

    @Transactional
    public Season deleteSeason(Long seasonId) {
        Season season = seasonRepository.findById(seasonId)
                .orElseThrow(() -> new AppException(ErrorCode.SEASON_NOT_FOUND));
        seasonRepository.deleteById(seasonId);
        return season;
    }
}
