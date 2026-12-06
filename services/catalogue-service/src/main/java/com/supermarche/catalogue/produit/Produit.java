package com.supermarche.catalogue.produit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "produit")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ean", nullable = false, length = 13)
    private String ean;

    @Column(name = "nom", nullable = false)
    private String nom;

    @Column(name = "marque")
    private String marque;

    @Column(name = "categorie", nullable = false)
    private String categorie;

    @Column(name = "prix_vente", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixVente;

    @Column(name = "taux_tva", nullable = false, precision = 4, scale = 2)
    private BigDecimal tauxTva;

    @Column(name = "vendu_au_poids", nullable = false)
    private boolean venduAuPoids;

    @Column(name = "actif", nullable = false)
    private boolean actif = true;

    @Column(name = "date_creation", nullable = false, updatable = false)
    private OffsetDateTime dateCreation;

    @Column(name = "date_modification", nullable = false)
    private OffsetDateTime dateModification;

    protected Produit() {
    }

    public Produit(String ean, String nom, String marque, String categorie,
                   BigDecimal prixVente, BigDecimal tauxTva, boolean venduAuPoids) {
        this.ean = ean;
        this.nom = nom;
        this.marque = marque;
        this.categorie = categorie;
        this.prixVente = prixVente;
        this.tauxTva = tauxTva;
        this.venduAuPoids = venduAuPoids;
    }

    @PrePersist
    void avantCreation() {
        OffsetDateTime maintenant = OffsetDateTime.now();
        this.dateCreation = maintenant;
        this.dateModification = maintenant;
    }

    @PreUpdate
    void avantModification() {
        this.dateModification = OffsetDateTime.now();
    }

    public Long getId() { return id; }
    public String getEan() { return ean; }
    public String getNom() { return nom; }
    public String getMarque() { return marque; }
    public String getCategorie() { return categorie; }
    public BigDecimal getPrixVente() { return prixVente; }
    public BigDecimal getTauxTva() { return tauxTva; }
    public boolean isVenduAuPoids() { return venduAuPoids; }
    public boolean isActif() { return actif; }
    public OffsetDateTime getDateCreation() { return dateCreation; }
    public OffsetDateTime getDateModification() { return dateModification; }
}