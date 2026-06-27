package com.recrutement.crud_alternance.infrastructure;

import com.recrutement.crud_alternance.domain.Formation;
import com.recrutement.crud_alternance.entity.FormationEntity;

// Cette classe sert uniquement de dictionnaire bilingue entre la Base de données et le Domaine
public class FormationMapper {

    // Traduit l'Entité (BDD) vers le Record (Domaine pur)
    public static Formation versDomaine(FormationEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Formation(
                entity.getId(),
                entity.getTitre(),
                entity.getDureeJours(),
                entity.getDateDebut(),
                entity.getEstCertifiante()
        );
    }

    // Traduit le Record (Domaine pur) vers l'Entité (BDD)
    public static FormationEntity versEntite(Formation domaine) {
        if (domaine == null) {
            return null;
        }
        FormationEntity entity = new FormationEntity();
        // Rappel : avec un record, on utilise domaine.id() et pas domaine.getId() !
        entity.setId(domaine.id());
        entity.setTitre(domaine.titre());
        entity.setDureeJours(domaine.dureeJours());
        entity.setDateDebut(domaine.dateDebut());
        entity.setEstCertifiante(domaine.estCertifiante());
        
        return entity;
    }
}