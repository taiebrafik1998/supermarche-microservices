package com.supermarche.catalogue.produit;

import java.math.BigDecimal;

public record CreationProduitRequest(
        String ean,
        String nom,
        String marque,
        String categorie,
        BigDecimal prixVente,
        BigDecimal tauxTva,
        boolean venduAuPoids
) {
}