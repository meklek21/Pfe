package com.cnss.contentieux_service.controller;

import com.cnss.contentieux_service.entity.ContentieuxStatus;
import com.cnss.contentieux_service.entity.EngagementStatus;
import com.cnss.contentieux_service.entity.PaiementStatus;
import com.cnss.contentieux_service.entity.SanctionStatus;
import com.cnss.contentieux_service.repository.ContentieuxRepository;
import com.cnss.contentieux_service.repository.EngagementRepository;
import com.cnss.contentieux_service.repository.PaiementRepository;
import com.cnss.contentieux_service.repository.SanctionRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final ContentieuxRepository contentieuxRepository;
    private final EngagementRepository engagementRepository;
    private final PaiementRepository paiementRepository;
    private final SanctionRepository sanctionRepository;

    public DashboardController(ContentieuxRepository contentieuxRepository, EngagementRepository engagementRepository,
                               PaiementRepository paiementRepository, SanctionRepository sanctionRepository) {
        this.contentieuxRepository = contentieuxRepository;
        this.engagementRepository = engagementRepository;
        this.paiementRepository = paiementRepository;
        this.sanctionRepository = sanctionRepository;
    }

    @GetMapping
    public Map<String, Object> stats() {
        return Map.of(
                "contentieuxOuverts", contentieuxRepository.countByStatut(ContentieuxStatus.OUVERT),
                "engagementsEnRetard", engagementRepository.countByStatut(EngagementStatus.EN_RETARD),
                "paiementsValides", paiementRepository.countByStatut(PaiementStatus.VALIDE),
                "sanctionsActives", sanctionRepository.countByStatut(SanctionStatus.ACTIVE)
        );
    }
}
