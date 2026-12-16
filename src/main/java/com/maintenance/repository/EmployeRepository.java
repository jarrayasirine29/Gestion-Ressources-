package com.maintenance.repository;

import com.maintenance.model.Employe;
import com.maintenance.model.StatutEmploye;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface EmployeRepository extends JpaRepository<Employe, String>, JpaSpecificationExecutor<Employe> {

    List<Employe> findByStatut(StatutEmploye statut);

    long countByStatut(StatutEmploye statut);

    // Valeurs distinctes pour peupler les listes deroulantes de filtres
    @Query("SELECT DISTINCT e.matSer FROM Employe e WHERE e.matSer IS NOT NULL ORDER BY e.matSer")
    List<String> findDistinctMatSer();

    @Query("SELECT DISTINCT e.codQual FROM Employe e WHERE e.codQual IS NOT NULL ORDER BY e.codQual")
    List<String> findDistinctCodQual();

    // ---------- Statistiques pour le tableau de bord ----------

    // Repartition Hommes / Femmes
    long countBySexe(String sexe);

    // Les 5 derniers employes en attente (les plus recents en date d'embauche)
    List<Employe> findTop5ByStatutOrderByDateEmbaucheDesc(StatutEmploye statut);

    // Repartition par qualification / poste (CODQUAL), du plus nombreux au moins nombreux
    @Query("SELECT e.codQual, COUNT(e) FROM Employe e WHERE e.codQual IS NOT NULL GROUP BY e.codQual ORDER BY COUNT(e) DESC")
    List<Object[]> countGroupByCodQual();

    // Repartition par service (MATSER), du plus nombreux au moins nombreux
    @Query("SELECT e.matSer, COUNT(e) FROM Employe e WHERE e.matSer IS NOT NULL GROUP BY e.matSer ORDER BY COUNT(e) DESC")
    List<Object[]> countGroupByMatSer();

    // Repartition des employes selon leur nombre d'enfants (NBRENF)
    @Query("SELECT e.nombreEnfants, COUNT(e) FROM Employe e GROUP BY e.nombreEnfants")
    List<Object[]> countGroupByNombreEnfants();

    // ---------- Module IA ----------

    // Nombre d'AUTRES employes qui ont deja ce CIN (detection de doublon)
    long countByCinAndMatEmpNot(String cin, String matEmp);

    // Dossiers qui attendent encore une decision (statut vide inclus), les plus recents d'abord
    @Query("SELECT e FROM Employe e WHERE e.statut IS NULL OR e.statut IN :statuts ORDER BY e.dateEmbauche DESC")
    List<Employe> findDossiersEnCours(@Param("statuts") Collection<StatutEmploye> statuts);
}
