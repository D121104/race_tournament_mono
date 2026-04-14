package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.Race;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RaceRepository extends JpaRepository<Race, Long> {

    List<Race> findBySeasonId(Long seasonId);

    Page<Race> findBySeasonId(Long seasonId, Pageable pageable);
}
