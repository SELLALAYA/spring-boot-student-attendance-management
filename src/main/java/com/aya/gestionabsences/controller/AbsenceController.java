package com.aya.gestionabsences.controller;

import com.aya.gestionabsences.entities.Absence;
import com.aya.gestionabsences.service.AbsenceService;
import com.aya.gestionabsences.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/absences")
public class AbsenceController {

    @Autowired
    private AbsenceService absenceService;

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping
    public String liste(@RequestParam(name = "etudiantId", required = false) Long etudiantId,
                        @RequestParam(name = "date", required = false)
                        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                        Model model) {
        List<Absence> absences;
        if (etudiantId != null) {
            absences = absenceService.getByEtudiant(etudiantId);
        } else if (date != null) {
            absences = absenceService.getByDate(date);
        } else {
            absences = absenceService.getAll();
        }
        model.addAttribute("absences", absences);
        model.addAttribute("etudiants", etudiantService.getAll());
        model.addAttribute("etudiantId", etudiantId);
        model.addAttribute("date", date);
        return "absences/list";
    }

    @GetMapping("/nouvelle")
    public String nouvelle(Model model) {
        Absence absence = new Absence();
        absence.setDateAbsence(LocalDate.now());
        model.addAttribute("absence", absence);
        model.addAttribute("etudiants", etudiantService.getAll());
        return "absences/form";
    }

    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("absence", absenceService.getById(id));
        model.addAttribute("etudiants", etudiantService.getAll());
        return "absences/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Absence absence,
                       @RequestParam("etudiantId") Long etudiantId) {
        absence.setEtudiant(etudiantService.getById(etudiantId));
        absenceService.save(absence);
        return "redirect:/absences";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        absenceService.delete(id);
        return "redirect:/absences";
    }
}