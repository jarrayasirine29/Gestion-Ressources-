package com.maintenance.repository;

import com.maintenance.model.PredictionIA;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PredictionIARepository extends JpaRepository<PredictionIA, Integer> {

    /** Derniere recommandation enregistree pour un employe. */
    Optional<PredictionIA> findFirstByMatEmpOrderByDatePredictionDesc(String matEmp);
}
