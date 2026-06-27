package com.recrutement.crud_alternance.repository;

import com.recrutement.crud_alternance.entity.FormationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormationRepository extends JpaRepository<FormationEntity, Long> {
}