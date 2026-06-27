package com.recrutement.crud_alternance.infrastructure;

import com.recrutement.crud_alternance.domain.Formation;
import com.recrutement.crud_alternance.domain.FormationPersistencePort;
import com.recrutement.crud_alternance.entity.FormationEntity;
import com.recrutement.crud_alternance.repository.FormationRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

// L'annotation @Component dit à Spring : "C'est toi qui gère cette classe de l'infrastructure"
@Component
public class FormationDatabaseAdapter implements FormationPersistencePort {

    private final FormationRepository repository;

    public FormationDatabaseAdapter(FormationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Formation sauvegarder(Formation formation) {
        // 1. On traduit le Record en Entité pour Hibernate
        FormationEntity entity = FormationMapper.versEntite(formation);
        // 2. On sauvegarde dans PostgreSQL
        FormationEntity entitySauvegardee = repository.save(entity);
        // 3. On retraduit l'Entité en Record pour le renvoyer au centre de l'Hexagone
        return FormationMapper.versDomaine(entitySauvegardee);
    }

    @Override
    public List<Formation> recupererToutes() {
        return repository.findAll()
                .stream()
                .map(FormationMapper::versDomaine) // On traduit toute la liste
                .toList();
    }

    @Override
    public Optional<Formation> recupererParId(Long id) {
        return repository.findById(id)
                .map(FormationMapper::versDomaine);
    }

    @Override
    public void supprimer(Long id) {
        repository.deleteById(id);
    }
}