package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.SponsorContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SponsorContractRepository extends JpaRepository<SponsorContract, Long> {
    List<SponsorContract> findAllByTournamentId(Long tournamentId);
    List<SponsorContract> findAllBySponsorId(Long sponsorId);
    List<SponsorContract> findAllBySeasonId(Long seasonId);
}
