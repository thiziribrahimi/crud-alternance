package com.recrutement.crud_alternance.controller;

import com.recrutement.crud_alternance.api.FormationsApi;
import com.recrutement.crud_alternance.dto.FormationDto;
import com.recrutement.crud_alternance.domain.Formation;
import com.recrutement.crud_alternance.domain.FormationUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FormationController implements FormationsApi {

    private final FormationUseCase formationUseCase;

   
    public FormationController(FormationUseCase formationUseCase) {
        this.formationUseCase = formationUseCase;
    }

    @Override
    public ResponseEntity<FormationDto> creerFormation(@RequestBody FormationDto formationDto) {
        Formation nouvelleFormation = formationUseCase.creerFormation(versDomaine(formationDto));
        return ResponseEntity.status(201).body(versDto(nouvelleFormation));
    }

    @Override
    public ResponseEntity<List<FormationDto>> recupererToutes() {
        return ResponseEntity.ok(
                formationUseCase.recupererToutes().stream().map(this::versDto).toList()
        );
    }

    @Override
    public ResponseEntity<FormationDto> recupererParId(@PathVariable Long id) {
        return formationUseCase.recupererParId(id)
                .map(this::versDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()); 
    }

    @Override
    public ResponseEntity<FormationDto> modifierFormation(@PathVariable Long id, @RequestBody FormationDto formationDetails) {
       
        Formation formationAMettreAJour = new Formation(
                id,
                formationDetails.getTitre(),
                formationDetails.getDureeJours(),
                formationDetails.getDateDebut(),
                formationDetails.getEstCertifiante()
        );
        
        
        Formation formationMiseAJour = formationUseCase.creerFormation(formationAMettreAJour);
        return ResponseEntity.ok(versDto(formationMiseAJour));
    }

    @Override
    public ResponseEntity<Void> supprimerFormation(@PathVariable Long id) {
        formationUseCase.supprimerFormation(id);
        return ResponseEntity.noContent().build();
    }

    private Formation versDomaine(FormationDto dto) {
        if (dto == null) {
            return null;
        }
        return new Formation(
                dto.getId(),
                dto.getTitre(),
                dto.getDureeJours(),
                dto.getDateDebut(),
                dto.getEstCertifiante()
        );
    }

    private FormationDto versDto(Formation formation) {
        if (formation == null) {
            return null;
        }
        return new FormationDto()
                .id(formation.id())
                .titre(formation.titre())
                .dureeJours(formation.dureeJours())
                .dateDebut(formation.dateDebut())
                .estCertifiante(formation.estCertifiante());
    }
}