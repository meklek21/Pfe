package com.cnss.contentieux_service.controller;

import com.cnss.contentieux_service.entity.Contentieux;
import com.cnss.contentieux_service.entity.ContentieuxStatus;
import com.cnss.contentieux_service.entity.User;
import com.cnss.contentieux_service.repository.ContentieuxRepository;
import com.cnss.contentieux_service.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/contentieux")
@CrossOrigin(origins = "*")
public class ContentieuxController {

    private final ContentieuxRepository contentieuxRepository;
    private final UserRepository userRepository;

    public ContentieuxController(ContentieuxRepository contentieuxRepository, UserRepository userRepository) {
        this.contentieuxRepository = contentieuxRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Contentieux> findAll() {
        return contentieuxRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        return contentieuxRepository.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Contentieux> create(@RequestBody Contentieux contentieux) {
        return ResponseEntity.ok(contentieuxRepository.save(contentieux));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam ContentieuxStatus status) {
        Optional<Contentieux> optionalContentieux = contentieuxRepository.findById(id);
        if (optionalContentieux.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Contentieux contentieux = optionalContentieux.get();
        contentieux.setStatut(status);
        return ResponseEntity.ok(contentieuxRepository.save(contentieux));
    }

    @PutMapping("/{id}/assign/{agentId}")
    public ResponseEntity<?> assignAgent(@PathVariable Long id, @PathVariable Long agentId) {
        Optional<Contentieux> optionalContentieux = contentieuxRepository.findById(id);
        Optional<User> optionalUser = userRepository.findById(agentId);
        if (optionalContentieux.isEmpty() || optionalUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Contentieux contentieux = optionalContentieux.get();
        contentieux.setAgentAssigne(optionalUser.get());
        return ResponseEntity.ok(contentieuxRepository.save(contentieux));
    }
}
