package com.cnss.contentieux_service.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "PAIEMENT")
public class Paiement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ENGAGEMENT_ID")
    private Engagement engagement;

    @Column(name = "MONTANT", precision = 12, scale = 2, nullable = false)
    private BigDecimal montant;

    @Column(name = "METHODE", nullable = false)
    private String methode;

    @Column(name = "REFERENCE_TRANSACTION", nullable = false, unique = true)
    private String referenceTransaction;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUT", nullable = false)
    private PaiementStatus statut = PaiementStatus.EN_ATTENTE;

    @Column(name = "DATE_PAIEMENT", nullable = false)
    private LocalDateTime datePaiement;

    @PrePersist
    public void prePersist() {
        datePaiement = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Engagement getEngagement() {
        return engagement;
    }

    public void setEngagement(Engagement engagement) {
        this.engagement = engagement;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public String getMethode() {
        return methode;
    }

    public void setMethode(String methode) {
        this.methode = methode;
    }

    public String getReferenceTransaction() {
        return referenceTransaction;
    }

    public void setReferenceTransaction(String referenceTransaction) {
        this.referenceTransaction = referenceTransaction;
    }

    public PaiementStatus getStatut() {
        return statut;
    }

    public void setStatut(PaiementStatus statut) {
        this.statut = statut;
    }

    public LocalDateTime getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDateTime datePaiement) {
        this.datePaiement = datePaiement;
    }
}
