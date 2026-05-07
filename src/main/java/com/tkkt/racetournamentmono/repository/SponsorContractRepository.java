package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.SponsorContract;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SponsorContractRepository extends JpaRepository<SponsorContract, Long> {
    @Override
    @NonNull
    @EntityGraph(attributePaths = {"sponsor", "tournament", "season"})
    List<SponsorContract> findAll();

    @Override
    @NonNull
    @EntityGraph(attributePaths = {"sponsor", "tournament", "season"})
    Optional<SponsorContract> findById(@NonNull Long id);

    @EntityGraph(attributePaths = {"sponsor", "tournament", "season"})
    List<SponsorContract> findAllByTournament_Id(Long tournamentId);

}
