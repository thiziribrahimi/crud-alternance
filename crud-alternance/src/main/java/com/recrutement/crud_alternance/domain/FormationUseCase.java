package com.recrutement.crud_alternance.domain;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// On utilise @Service pour que Spring le détecte, mais la classe reste très pure :
// elle ne dépend QUE du Record et du Port métier.
@Service
public class FormationUseCase {

    private final FormationPersistencePort persistencePort;

    // Le Use Case demande un "Port" pour fonctionner.
    // Magie de Spring : il va automatiquement brancher votre "FormationDatabaseAdapter" sur cette prise !
    public FormationUseCase(FormationPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    public Formation creerFormation(Formation formation) {
        // C'est ICI que l'on mettrait les règles métier pures
        // (Exemple : if (formation.dureeJours() < 0) throw new IllegalArgumentException...)
        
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