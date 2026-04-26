package com.cnss.contentieux_service.controller;

import com.cnss.contentieux_service.entity.Contentieux;
import com.cnss.contentieux_service.entity.Engagement;
import com.cnss.contentieux_service.entity.EngagementStatus;
import com.cnss.contentieux_service.repository.ContentieuxRepository;
import com.cnss.contentieux_service.repository.EngagementRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/engagements")
@CrossOrigin(origins = "*")
public class EngagementController {
    private final EngagementRepository engagementRepository;
    private final ContentieuxRepository contentieuxRepository;

    public EngagementController(EngagementRepository engagementRepository, ContentieuxRepository contentieuxRepository) {
        this.engagementRepository = engagementRepository;
        this.contentieuxRepository = contentieuxRepository;
    }

    @GetMapping
    public List<Engagement> findAll() {
        return engagementRepository.findAll();
    }

    @GetMapping("/contentieux/{contentieuxId}")
    public List<Engagement> findByContentieux(@PathVariable Long contentieuxId) {
        return engagementRepository.findByContentieuxId(contentieuxId);
    }

    @PostMapping("/contentieux/{contentieuxId}")
    public ResponseEntity<?> create(@PathVariable Long contentieuxId, @RequestBody Engagement engagement) {
        Optional<Contentieux> contentieux = contentieuxRepository.findById(contentieuxId);
        if (contentieux.isEmpty()) {
            return ResponseEntity.badRequest().body("Contentieux introuvable");
        }
        engagement.setContentieux(contentieux.get());
        return ResponseEntity.ok(engagementRepository.save(engagement));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam EngagementStatus status) {
        Optional<Engagement> engagement = engagementRepository.findById(id);
        if (engagement.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Engagement toUpdate = engagement.get();
        toUpdate.setStatut(status);
        return ResponseEntity.ok(engagementRepository.save(toUpdate));
    }
}
