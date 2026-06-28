package com.recrutement.crud_alternance.domain;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FormationUseCase {

    private final FormationPersistencePort persistencePort;

    public FormationUseCase(FormationPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    public Formation creerFormation(Formation formation) {
        // C'est ICI que l'on mettrait les règles métier pures
       
        
        return persistencePort.sauvegarder(formation);
    }

    public List<Formation> recupererToutes() {
        return persistencePort.recupererToutes();
    }

    public Optional<Formation> recupererParId(Long id) {
        return persistencePort.recupererParId(id);
    }

    public void supprimerFormation(Long id) {
        persistencePort.supprimer(id);
    }
}