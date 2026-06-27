package com.recrutement.crud_alternance.controller;

import com.recrutement.crud_alternance.domain.Formation;
import com.recrutement.crud_alternance.domain.FormationUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Le Controller est un "Adaptateur Web". Il ne connaît QUE le UseCase et le Record métier.
@RestController
@RequestMapping("/api/formations")
public class FormationController {

    private final FormationUseCase formationUseCase;

    // Spring injecte automatiquement notre UseCase ici
    public FormationController(FormationUseCase formationUseCase) {
        this.formationUseCase = formationUseCase;
    }

    @PostMapping
    public ResponseEntity<Formation> creerFormation(@RequestBody Formation formation) {
        Formation nouvelleFormation = formationUseCase.creerFormation(formation);
        return new ResponseEntity<>(nouvelleFormation, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Formation>> recupererToutes() {
        return ResponseEntity.ok(formationUseCase.recupererToutes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Formation> recupererParId(@PathVariable Long id) {
        return formationUseCase.recupererParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()); // 404 si Optional vide
    }

    @PutMapping("/{id}")
    public ResponseEntity<Formation> modifierFormation(@PathVariable Long id, @RequestBody Formation formationDetails) {
        // Avec un Record, on ne peut pas faire de "set", on recrée une nouvelle instance avec l'ID
        Formation formationAMettreAJour = new Formation(
                id,
                formationDetails.titre(),
                formationDetails.dureeJours(),
                formationDetails.dateDebut(),
                formationDetails.estCertifiante()
        );
        
        // On renvoie l'objet recréé au UseCase
        Formation formationMiseAJour = formationUseCase.creerFormation(formationAMettreAJour);
        return ResponseEntity.ok(formationMiseAJour);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerFormation(@PathVariable Long id) {
        formationUseCase.supprimerFormation(id);
        return ResponseEntity.noContent().build();
    }
}