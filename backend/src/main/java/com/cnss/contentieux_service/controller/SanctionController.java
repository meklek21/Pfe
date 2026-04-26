package com.cnss.contentieux_service.controller;

import com.cnss.contentieux_service.entity.Contentieux;
import com.cnss.contentieux_service.entity.Sanction;
import com.cnss.contentieux_service.entity.SanctionStatus;
import com.cnss.contentieux_service.repository.ContentieuxRepository;
import com.cnss.contentieux_service.repository.SanctionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sanctions")
@CrossOrigin(origins = "*")
public class SanctionController {
    private final SanctionRepository sanctionRepository;
    private final ContentieuxRepository contentieuxRepository;

    public SanctionController(SanctionRepository sanctionRepository, ContentieuxRepository contentieuxRepository) {
        this.sanctionRepository = sanctionRepository;
        this.contentieuxRepository = contentieuxRepository;
    }

    @GetMapping
    public List<Sanction> findAll() {
        return sanctionRepository.findAll();
    }

    @GetMapping("/contentieux/{contentieuxId}")
    public List<Sanction> findByContentieux(@PathVariable Long contentieuxId) {
        return sanctionRepository.findByContentieuxId(contentieuxId);
    }

    @PostMapping("/contentieux/{contentieuxId}")
    public ResponseEntity<?> create(@PathVariable Long contentieuxId, @RequestBody Sanction sanction) {
        Optional<Contentieux> contentieux = contentieuxRepository.findById(contentieuxId);
        if (contentieux.isEmpty()) {
            return ResponseEntity.badRequest().body("Contentieux introuvable");
        }
        sanction.setContentieux(contentieux.get());
        return ResponseEntity.ok(sanctionRepository.save(sanction));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam SanctionStatus status) {
        Optional<Sanction> sanction = sanctionRepository.findById(id);
        if (sanction.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Sanction toUpdate = sanction.get();
        toUpdate.setStatut(status);
        return ResponseEntity.ok(sanctionRepository.save(toUpdate));
    }
}
