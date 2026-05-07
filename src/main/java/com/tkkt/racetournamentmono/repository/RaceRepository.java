package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.Race;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RaceRepository extends JpaRepository<Race, Long> {

    List<Race> findBySeason_Id(Long seasonId);
}
