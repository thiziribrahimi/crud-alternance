package com.recrutement.crud_alternance.domain;

import java.time.LocalDate;

public record Formation(
        Long id,
        String titre,
        Integer dureeJours,
        LocalDate dateDebut,
        Boolean estCertifiante) {}
