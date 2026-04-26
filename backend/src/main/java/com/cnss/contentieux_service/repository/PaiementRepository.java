package com.cnss.contentieux_service.repository;

import com.cnss.contentieux_service.entity.Paiement;
import com.cnss.contentieux_service.entity.PaiementStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    List<Paiement> findByEngagementId(Long engagementId);
    long countByStatut(PaiementStatus statut);
}
