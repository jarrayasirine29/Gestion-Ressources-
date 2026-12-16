/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.maintenance.repository;
import com.maintenance.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
/**
 *
 * @author LOQ GAMING
 */
public interface ExperienceRepository extends JpaRepository<Experience, Long> {
      List<Experience> findByMatEmp(String matEmp);
    
}
