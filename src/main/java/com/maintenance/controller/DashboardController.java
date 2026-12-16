
package com.maintenance.controller;

import com.noura.gestion_employes.dto.SerieDonnees;
import com.noura.gestion_employes.service.StatistiqueService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Page d'accueil (menu) et tableau de bord statistique.
 */
@Controller
public class DashboardController {

    private final StatistiqueService statistiqueService;

    public DashboardController(StatistiqueService statistiqueService) {
        this.statistiqueService = statistiqueService;
    }

    @GetMapping({"/", "/menu"})
    public String menu() {
        return "menu";
    }

    @GetMapping("/tableau-de-bord")
    public String tableauDeBord(Model model) {
        model.addAttribute("totalEmployes", statistiqueService.totalEmployes());
        model.addAttribute("totalEnAttente", statistiqueService.totalEnAttente());
        model.addAttribute("totalDepartements", statistiqueService.totalDepartements());
        model.addAttribute("nouveauxCeMois", statistiqueService.totalCeMois());

        ajouterSerie(model, "services", statistiqueService.statsServices());
        ajouterSerie(model, "sexe", statistiqueService.statsSexe());
        ajouterSerie(model, "qualifs", statistiqueService.statsQualifications());
        ajouterSerie(model, "enfants", statistiqueService.statsNombreEnfants());

        return "tableau-de-bord";
    }

    private void ajouterSerie(Model model, String prefixe, SerieDonnees serie) {
        model.addAttribute(prefixe + "Labels", serie.getLabels());
        model.addAttribute(prefixe + "Data", serie.getData());
    }
}
