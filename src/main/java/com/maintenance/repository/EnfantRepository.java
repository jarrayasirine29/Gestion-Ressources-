package com.maintenance.repository;

import com.maintenance.model.Enfant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnfantRepository extends JpaRepository<Enfant, Enfant.EnfantId> {

    List<Enfant> findByMatEmp(String matEmp);
}