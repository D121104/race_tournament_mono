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

import java.util.ArrayList;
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
    public List<SponsorContractResponse> getContractsByTournamentId(Long tournamentId) {
        return sponsorContractRepository.findAllByTournamentId(tournamentId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public SponsorContractResponse getContractById(Long id) {
        SponsorContract contract = sponsorContractRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.SPONSOR_CONTRACT_NOT_FOUND));
        return toResponse(contract);
    }

    @Transactional
    public SponsorContractResponse createContract(CreateSponsorContractRequest request) {
        // Validate sponsor exists
        sponsorRepository.findById(request.getSponsorId())
                .orElseThrow(() -> new AppException(ErrorCode.SPONSOR_NOT_FOUND));

        // Validate tournament exists
        tournamentRepository.findById(request.getTournamentId())
                .orElseThrow(() -> new AppException(ErrorCode.TOURNAMENT_NOT_FOUND));

        // Validate season if provided
        if (request.getSeasonId() != null) {
            seasonRepository.findById(request.getSeasonId())
                    .orElseThrow(() -> new AppException(ErrorCode.SEASON_NOT_FOUND));
        }

        // Build contract
        SponsorContract contract = SponsorContract.builder()
                .sponsorId(request.getSponsorId())
                .tournamentId(request.getTournamentId())
                .seasonId(request.getSeasonId())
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
                ContractRequirementMapping mapping = ContractRequirementMapping.builder()
                        .contractId(contract.getId())
                        .requirementId(reqId)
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
                        .contractId(contract.getId())
                        .requirementId(requirement.getId())
                        .build();
                contractRequirementMappingRepository.save(mapping);
            }
        }

        return toResponse(contract);
    }

    @Transactional
    public SponsorContractResponse updateContract(Long id, UpdateSponsorContractRequest request) {
        SponsorContract contract = sponsorContractRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.SPONSOR_CONTRACT_NOT_FOUND));

        if (request.getContractValue() != null) {
            contract.setContractValue(request.getContractValue());
        }
        if (request.getStartDate() != null) {
            contract.setStartDate(request.getStartDate());
        }
        if (request.getEndDate() != null) {
            contract.setEndDate(request.getEndDate());
        }
        if (request.getStatus() != null) {
            contract.setStatus(request.getStatus());
        }
        if (request.getTerms() != null) {
            contract.setTerms(request.getTerms());
        }

        // Update requirements if provided - delete old mappings and create new ones
        if (request.getRequirementIds() != null) {
            contractRequirementMappingRepository.deleteAllByContractId(contract.getId());

            for (Long reqId : request.getRequirementIds()) {
                ContractRequirementMapping mapping = ContractRequirementMapping.builder()
                        .contractId(contract.getId())
                        .requirementId(reqId)
                        .build();
                contractRequirementMappingRepository.save(mapping);
            }

            // Create and add new requirements
            if (request.getNewRequirements() != null && !request.getNewRequirements().isEmpty()) {
                for (CreateSponsorContractRequest.NewRequirement newReq : request.getNewRequirements()) {
                    ContractRequirement requirement = ContractRequirement.builder()
                            .requirementName(newReq.getRequirementName())
                            .description(newReq.getDescription())
                            .category(newReq.getCategory())
                            .build();
                    requirement = contractRequirementRepository.save(requirement);

                    ContractRequirementMapping mapping = ContractRequirementMapping.builder()
                            .contractId(contract.getId())
                            .requirementId(requirement.getId())
                            .build();
                    contractRequirementMappingRepository.save(mapping);
                }
            }
        }

        contract = sponsorContractRepository.save(contract);
        return toResponse(contract);
    }

    @Transactional
    public SponsorContractResponse activateContract(Long id) {
        SponsorContract contract = sponsorContractRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.SPONSOR_CONTRACT_NOT_FOUND));
        contract.setStatus(SponsorContractStatus.ACTIVE);
        contract = sponsorContractRepository.save(contract);
        return toResponse(contract);
    }

    @Transactional
    public SponsorContractResponse cancelContract(Long id) {
        SponsorContract contract = sponsorContractRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.SPONSOR_CONTRACT_NOT_FOUND));
        contract.setStatus(SponsorContractStatus.CANCELLED);
        contract = sponsorContractRepository.save(contract);
        return toResponse(contract);
    }

    @Transactional
    public SponsorContractResponse deleteContract(Long id) {
        SponsorContract contract = sponsorContractRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.SPONSOR_CONTRACT_NOT_FOUND));
        SponsorContractResponse response = toResponse(contract);
        // Delete mappings first
        contractRequirementMappingRepository.deleteAllByContractId(id);
        sponsorContractRepository.delete(contract);
        return response;
    }

    private SponsorContractResponse toResponse(SponsorContract contract) {
        Sponsor sponsor = sponsorRepository.findById(contract.getSponsorId()).orElse(null);
        Tournament tournament = tournamentRepository.findById(contract.getTournamentId()).orElse(null);
        Season season = contract.getSeasonId() != null
                ? seasonRepository.findById(contract.getSeasonId()).orElse(null)
                : null;

        // Get requirements via mapping table
        List<ContractRequirementMapping> mappings = contractRequirementMappingRepository
                .findAllByContractId(contract.getId());
        List<ContractRequirement> requirements = new ArrayList<>();
        for (ContractRequirementMapping mapping : mappings) {
            contractRequirementRepository.findById(mapping.getRequirementId())
                    .ifPresent(requirements::add);
        }

        return SponsorContractResponse.builder()
                .id(contract.getId())
                .sponsorId(contract.getSponsorId())
                .sponsorName(sponsor != null ? sponsor.getSponsorName() : null)
                .tournamentId(contract.getTournamentId())
                .tournamentName(tournament != null ? tournament.getTournamentName() : null)
                .seasonId(contract.getSeasonId())
                .seasonName(season != null ? season.getSeasonName() : null)
                .contractValue(contract.getContractValue())
                .startDate(contract.getStartDate())
                .endDate(contract.getEndDate())
                .status(contract.getStatus())
                .terms(contract.getTerms())
                .requirements(requirements)
                .build();
    }
}
