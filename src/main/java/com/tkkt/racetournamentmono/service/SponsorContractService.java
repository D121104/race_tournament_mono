package com.tkkt.racetournamentmono.service;

import com.tkkt.racetournamentmono.common.SponsorContractStatus;
import com.tkkt.racetournamentmono.dto.request.sponsor_contract.CreateSponsorContractRequest;
import com.tkkt.racetournamentmono.dto.request.sponsor_contract.UpdateSponsorContractRequest;
import com.tkkt.racetournamentmono.dto.response.SponsorContractResponse;
import com.tkkt.racetournamentmono.entity.*;
import com.tkkt.racetournamentmono.exception.AppException;
import com.tkkt.racetournamentmono.exception.ErrorCode;
import com.tkkt.racetournamentmono.repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class SponsorContractService {

    private final SponsorContractRepository sponsorContractRepository;
    private final SponsorRepository sponsorRepository;
    private final TournamentRepository tournamentRepository;
    private final SeasonRepository seasonRepository;
    private final ContractRequirementRepository contractRequirementRepository;
    private final ContractRequirementMappingRepository contractRequirementMappingRepository;

    @Transactional(readOnly = true)
    public List<SponsorContractResponse> getAllContracts() {
        return sponsorContractRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public SponsorContractResponse getContractById(Long id) {
        return toResponse(getContractOrThrow(id));
    }

    @Transactional
    public SponsorContractResponse createContract(CreateSponsorContractRequest request) {
        Sponsor sponsor = sponsorRepository.findById(request.getSponsorId())
            .orElseThrow(() -> new AppException(ErrorCode.SPONSOR_NOT_FOUND));

        Tournament tournament = tournamentRepository.findById(request.getTournamentId())
            .orElseThrow(() -> new AppException(ErrorCode.TOURNAMENT_NOT_FOUND));

        Season season = null;
        if (request.getSeasonId() != null) {
            season = seasonRepository.findById(request.getSeasonId())
                .orElseThrow(() -> new AppException(ErrorCode.SEASON_NOT_FOUND));
        }

        // Build contract
        SponsorContract contract = SponsorContract.builder()
            .sponsor(sponsor)
            .tournament(tournament)
            .season(season)
                .contractValue(request.getContractValue())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .status(SponsorContractStatus.DRAFT)
                .terms(request.getTerms())
                .build();

        contract = sponsorContractRepository.save(contract);

        // Add existing requirements via mapping table
        if (request.getRequirementIds() != null && !request.getRequirementIds().isEmpty()) {
            for (Long reqId : request.getRequirementIds()) {
                ContractRequirement requirement = contractRequirementRepository.findById(reqId)
                        .orElseThrow(() -> new AppException(ErrorCode.CONTRACT_REQUIREMENT_NOT_FOUND));
                ContractRequirementMapping mapping = ContractRequirementMapping.builder()
                        .contract(contract)
                        .requirement(requirement)
                        .build();
                contractRequirementMappingRepository.save(mapping);
            }
        }

        // Create and add new requirements via mapping table
        if (request.getNewRequirements() != null && !request.getNewRequirements().isEmpty()) {
            for (CreateSponsorContractRequest.NewRequirement newReq : request.getNewRequirements()) {
                ContractRequirement requirement = ContractRequirement.builder()
                        .requirementName(newReq.getRequirementName())
                        .description(newReq.getDescription())
                        .category(newReq.getCategory())
                        .build();
                requirement = contractRequirementRepository.save(requirement);

                ContractRequirementMapping mapping = ContractRequirementMapping.builder()
                    .contract(contract)
                    .requirement(requirement)
                        .build();
                contractRequirementMappingRepository.save(mapping);
            }
        }

        return toResponse(getContractOrThrow(contract.getId()));
    }

    private SponsorContractResponse toResponse(SponsorContract contract) {
        Sponsor sponsor = contract.getSponsor();
        Tournament tournament = contract.getTournament();
        Season season = contract.getSeason();

        List<ContractRequirementMapping> mappings =
            contractRequirementMappingRepository.findAllByContract_Id(contract.getId());
        List<ContractRequirement> requirements = mappings.stream()
            .map(ContractRequirementMapping::getRequirement)
            .filter(requirement -> requirement != null)
            .collect(Collectors.toList());

        Long sponsorId = sponsor != null ? sponsor.getId() : null;
        Long tournamentId = tournament != null ? tournament.getId() : null;
        Long seasonId = season != null ? season.getId() : null;

        return SponsorContractResponse.builder()
                .id(contract.getId())
                .sponsorId(sponsorId)
                .sponsorName(sponsor != null ? sponsor.getSponsorName() : null)
                .tournamentId(tournamentId)
                .tournamentName(tournament != null ? tournament.getTournamentName() : null)
                .seasonId(seasonId)
                .seasonName(season != null ? season.getSeasonName() : null)
                .contractValue(contract.getContractValue())
                .startDate(contract.getStartDate())
                .endDate(contract.getEndDate())
                .status(contract.getStatus())
                .terms(contract.getTerms())
                .requirements(requirements)
                .build();
    }

    private SponsorContract getContractOrThrow(Long id) {
        return sponsorContractRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.SPONSOR_CONTRACT_NOT_FOUND));
    }
}
