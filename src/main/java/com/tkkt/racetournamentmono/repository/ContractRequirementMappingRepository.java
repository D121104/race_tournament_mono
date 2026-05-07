package com.tkkt.racetournamentmono.repository;

import com.tkkt.racetournamentmono.entity.ContractRequirementMapping;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContractRequirementMappingRepository extends JpaRepository<ContractRequirementMapping, Long> {
    @EntityGraph(attributePaths = {"requirement"})
    List<ContractRequirementMapping> findAllByContract_Id(Long contractId);

    void deleteAllByContract_Id(Long contractId);
}
