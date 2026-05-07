package com.tkkt.racetournamentmono.service;

import com.tkkt.racetournamentmono.dto.request.sponsor.CreateSponsorRequest;
import com.tkkt.racetournamentmono.dto.request.sponsor.UpdateSponsorRequest;
import com.tkkt.racetournamentmono.entity.Sponsor;
import com.tkkt.racetournamentmono.exception.AppException;
import com.tkkt.racetournamentmono.exception.ErrorCode;
import com.tkkt.racetournamentmono.repository.SponsorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class SponsorService {

    private final SponsorRepository sponsorRepository;

    @Transactional(readOnly = true)
    public List<Sponsor> getAllSponsors() {
        return sponsorRepository.findAll();
    }

    @Transactional
    public Sponsor createSponsor(CreateSponsorRequest request) {
        Sponsor sponsor = Sponsor.builder()
                .sponsorName(request.getSponsorName())
                .industry(request.getIndustry())
                .contactEmail(request.getContactEmail())
                .contactPhone(request.getContactPhone())
                .build();
        return sponsorRepository.save(sponsor);
    }

}
