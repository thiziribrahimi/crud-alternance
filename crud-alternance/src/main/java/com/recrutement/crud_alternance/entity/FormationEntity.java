package com.recrutement.crud_alternance.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "formations")
public class FormationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private Integer dureeJours;
    private LocalDate dateDebut;
    private Boolean estCertifiante;

    public FormationEntity() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public Integer getDureeJours() { return dureeJours; }
    public void setDureeJours(Integer dureeJours) { this.dureeJours = dureeJours; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public Boolean getEstCertifiante() { return estCertifiante; }
    public void setEstCertifiante(Boolean estCertifiante) { this.estCertifiante = estCertifiante; }
}