package com.supermarche.catalogue.produit;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProduitService {

    private final ProduitRepository produitRepository;

    public ProduitService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    @Transactional
    public Produit creer(CreationProduitRequest demande) {
        if (produitRepository.existsByEan(demande.ean())) {
            throw new ProduitDejaExistantException(demande.ean());
        }

        Produit produit = new Produit(
                demande.ean(),
                demande.nom(),
                demande.marque(),
                demande.categorie(),
                demande.prixVente(),
                demande.tauxTva(),
                demande.venduAuPoids()
        );

        return produitRepository.save(produit);
    }
}