package com.cnss.contentieux_service.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "CONTENTIEUX")
public class Contentieux {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "REFERENCE_DOSSIER", nullable = false, unique = true)
    private String referenceDossier;

    @Column(name = "DESCRIPTION", length = 2000)
    private String description;

    @Column(name = "ENTREPRISE", nullable = false)
    private String entreprise;

    @Column(name = "MONTANT_RECLAME", precision = 12, scale = 2)
    private BigDecimal montantReclame;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUT", nullable = false)
    private ContentieuxStatus statut = ContentieuxStatus.OUVERT;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AGENT_ASSIGNE_ID")
    private User agentAssigne;

    @Column(name = "CREATED_AT", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReferenceDossier() {
        return referenceDossier;
    }

    public void setReferenceDossier(String referenceDossier) {
        this.referenceDossier = referenceDossier;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEntreprise() {
        return entreprise;
    }

    public void setEntreprise(String entreprise) {
        this.entreprise = entreprise;
    }

    public BigDecimal getMontantReclame() {
        return montantReclame;
    }

    public void setMontantReclame(BigDecimal montantReclame) {
        this.montantReclame = montantReclame;
    }

    public ContentieuxStatus getStatut() {
        return statut;
    }

    public void setStatut(ContentieuxStatus statut) {
        this.statut = statut;
    }

    public User getAgentAssigne() {
        return agentAssigne;
    }

    public void setAgentAssigne(User agentAssigne) {
        this.agentAssigne = agentAssigne;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
