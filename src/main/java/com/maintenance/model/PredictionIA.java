package com.maintenance.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Historique des recommandations du modele IA (table PREDICTION_IA).
 * Creee par sql/01_ajout_ia.sql.
 */
@Entity
@Table(name = "PREDICTION_IA")
public class PredictionIA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PREDICTION")
    private Integer id;

    @Column(name = "MATEMP", length = 10, nullable = false)
    private String matEmp;

    @Column(name = "DECISION", length = 10, nullable = false)
    private String decision;                       // VALIDER / REJETER

    @Column(name = "PROBA_REJET", nullable = false)
    private Double probaRejet;                     // 0 a 1

    @Column(name = "NIVEAU_RISQUE", length = 10)
    private String niveauRisque;                   // FAIBLE / MOYEN / ELEVE

    @Column(name = "RAISONS", length = 1000)
    private String raisons;                        // separees par " | "

    @Column(name = "VERSION_MODELE", length = 40)
    private String versionModele;

    @Column(name = "DATE_PREDICTION", nullable = false)
    private LocalDateTime datePrediction = LocalDateTime.now();

    public PredictionIA() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getMatEmp() { return matEmp; }
    public void setMatEmp(String matEmp) { this.matEmp = matEmp; }
    public String getDecision() { return decision; }
    public void setDecision(String decision) { this.decision = decision; }
    public Double getProbaRejet() { return probaRejet; }
    public void setProbaRejet(Double probaRejet) { this.probaRejet = probaRejet; }
    public String getNiveauRisque() { return niveauRisque; }
    public void setNiveauRisque(String niveauRisque) { this.niveauRisque = niveauRisque; }
    public String getRaisons() { return raisons; }
    public void setRaisons(String raisons) { this.raisons = raisons; }
    public String getVersionModele() { return versionModele; }
    public void setVersionModele(String versionModele) { this.versionModele = versionModele; }
    public LocalDateTime getDatePrediction() { return datePrediction; }
    public void setDatePrediction(LocalDateTime datePrediction) { this.datePrediction = datePrediction; }
}
