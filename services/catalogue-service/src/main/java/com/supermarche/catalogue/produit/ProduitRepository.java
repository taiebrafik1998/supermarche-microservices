package com.supermarche.catalogue.produit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProduitRepository extends JpaRepository<Produit, Long> {

    Optional<Produit> findByEan(String ean);

    boolean existsByEan(String ean);
}