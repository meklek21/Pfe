package com.cnss.contentieux_service.controller;

import com.cnss.contentieux_service.entity.Engagement;
import com.cnss.contentieux_service.entity.EngagementStatus;
import com.cnss.contentieux_service.entity.Paiement;
import com.cnss.contentieux_service.entity.PaiementStatus;
import com.cnss.contentieux_service.repository.EngagementRepository;
import com.cnss.contentieux_service.repository.PaiementRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/paiements")
@CrossOrigin(origins = "*")
public class PaiementController {
    private final PaiementRepository paiementRepository;
    private final EngagementRepository engagementRepository;

    public PaiementController(PaiementRepository paiementRepository, EngagementRepository engagementRepository) {
        this.paiementRepository = paiementRepository;
        this.engagementRepository = engagementRepository;
    }

    @GetMapping
    public List<Paiement> findAll() {
        return paiementRepository.findAll();
    }

    @GetMapping("/engagement/{engagementId}")
    public List<Paiement> findByEngagement(@PathVariable Long engagementId) {
        return paiementRepository.findByEngagementId(engagementId);
    }

    @PostMapping("/engagement/{engagementId}")
    @Transactional
    public ResponseEntity<?> create(@PathVariable Long engagementId, @RequestBody Paiement paiement) {
        Optional<Engagement> engagementOptional = engagementRepository.findById(engagementId);
        if (engagementOptional.isEmpty()) {
            return ResponseEntity.badRequest().body("Engagement introuvable");
        }

        Engagement engagement = engagementOptional.get();
        paiement.setEngagement(engagement);
        paiement.setStatut(PaiementStatus.VALIDE);
        Paiement savedPaiement = paiementRepository.save(paiement);

        BigDecimal newTotalPaid = engagement.getMontantPaye().add(paiement.getMontant());
        engagement.setMontantPaye(newTotalPaid);
        if (newTotalPaid.compareTo(engagement.getMontantDu()) >= 0) {
            engagement.setStatut(EngagementStatus.HONORE);
        } else {
            engagement.setStatut(EngagementStatus.VALIDE);
        }
        engagementRepository.save(engagement);

        return ResponseEntity.ok(savedPaiement);
    }
}
