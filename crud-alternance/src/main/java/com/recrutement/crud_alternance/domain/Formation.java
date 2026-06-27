package com.recrutement.crud_alternance.domain;

import java.time.LocalDate;

// C'est un RECORD ! Pur Java, immuable, sans aucune annotation technique.
public record Formation(
        Long id,
        String titre,
        Integer dureeJours,
        LocalDate dateDebut,
        Boolean estCertifiante
) {
    // Le record crée automatiquement les getters ( ex: formation.titre() ), 
    // le constructeur complet, le equals et le hashCode !
}