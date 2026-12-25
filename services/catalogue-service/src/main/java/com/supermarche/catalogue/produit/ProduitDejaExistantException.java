package com.supermarche.catalogue.produit;

public class ProduitDejaExistantException extends RuntimeException {

    public ProduitDejaExistantException(String ean) {
        super("Un produit avec l'EAN " + ean + " existe déjà");
    }
}