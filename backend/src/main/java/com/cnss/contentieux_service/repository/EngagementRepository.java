package com.cnss.contentieux_service.repository;

import com.cnss.contentieux_service.entity.Engagement;
import com.cnss.contentieux_service.entity.EngagementStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EngagementRepository extends JpaRepository<Engagement, Long> {
    List<Engagement> findByContentieuxId(Long contentieuxId);
    long countByStatut(EngagementStatus statut);
}
