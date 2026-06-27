package com.recrutement.crud_alternance.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// On dit à JUnit d'utiliser Mockito pour "simuler" les dépendances
@ExtendWith(MockitoExtension.class)
class FormationUseCaseTest {

    // 1. On "MOCK" (simule) le Port. On ne veut pas de vraie base de données ici !
    @Mock
    private FormationPersistencePort persistencePort;

    // 2. On injecte ce faux Port dans notre vrai UseCase
    @InjectMocks
    private FormationUseCase formationUseCase;

    @Test
    void doitCreerUneFormation() {
        // --- ARRANGE (Préparation des données) ---
        Formation formationEnvoyee = new Formation(null, "Test unitaire", 3, LocalDate.now(), true);
        Formation formationSauvegardee = new Formation(1L, "Test unitaire", 3, LocalDate.now(), true);
        
        // On dit à notre faux Port : "Si on te demande de sauvegarder n'importe quelle formation, renvoie 'formationSauvegardee'"
        when(persistencePort.sauvegarder(any(Formation.class))).thenReturn(formationSauvegardee);

        // --- ACT (Action : on appelle la vraie méthode métier) ---
        Formation resultat = formationUseCase.creerFormation(formationEnvoyee);

        // --- ASSERT (Vérification) ---
        assertNotNull(resultat);
        assertEquals(1L, resultat.id()); // On vérifie que l'ID a bien été généré
        assertEquals("Test unitaire", resultat.titre());
        
        // On vérifie que le port a bien été appelé exactement UNE fois
        verify(persistencePort, times(1)).sauvegarder(formationEnvoyee);
    }

    @Test
    void doitRecupererToutesLesFormations() {
        // --- ARRANGE ---
        Formation f1 = new Formation(1L, "Java", 5, LocalDate.now(), true);
        Formation f2 = new Formation(2L, "Spring", 3, LocalDate.now(), false);
        when(persistencePort.recupererToutes()).thenReturn(List.of(f1, f2));

        // --- ACT ---
        List<Formation> resultat = formationUseCase.recupererToutes();

        // --- ASSERT ---
        assertEquals(2, resultat.size());
        assertEquals("Java", resultat.get(0).titre());
        verify(persistencePort, times(1)).recupererToutes();
    }

    @Test
    void doitRecupererFormationParId() {
        // --- ARRANGE ---
        Formation f1 = new Formation(1L, "Java", 5, LocalDate.now(), true);
        when(persistencePort.recupererParId(1L)).thenReturn(Optional.of(f1));

        // --- ACT ---
        Optional<Formation> resultat = formationUseCase.recupererParId(1L);

        // --- ASSERT ---
        assertTrue(resultat.isPresent());
        assertEquals("Java", resultat.get().titre());
    }
}