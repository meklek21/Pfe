package com.cnss.contentieux_service.repository;

import com.cnss.contentieux_service.entity.Contentieux;
import com.cnss.contentieux_service.entity.ContentieuxStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentieuxRepository extends JpaRepository<Contentieux, Long> {
    long countByStatut(ContentieuxStatus statut);
}
