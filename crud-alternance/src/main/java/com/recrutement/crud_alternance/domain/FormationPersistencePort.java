package com.recrutement.crud_alternance.domain;

import java.util.List;
import java.util.Optional;

public interface FormationPersistencePort {
    Formation sauvegarder(Formation formation);
    List<Formation> recupererToutes();
    Optional<Formation> recupererParId(Long id);
    void supprimer(Long id);
}