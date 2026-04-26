package com.cnss.contentieux_service.repository;

import com.cnss.contentieux_service.entity.Sanction;
import com.cnss.contentieux_service.entity.SanctionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SanctionRepository extends JpaRepository<Sanction, Long> {
    List<Sanction> findByContentieuxId(Long contentieuxId);
    long countByStatut(SanctionStatus statut);
}
