package com.groupeisi.etudiants.controller;

import com.groupeisi.etudiants.entity.Etudiant;
import com.groupeisi.etudiants.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur Spring MVC : CRUD des étudiants (vues JSP + JSTL).
 */
@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping({"", "/"})
    public String list(Model model) {
        model.addAttribute("etudiants", etudiantService.findAll());
        return "list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        model.addAttribute("edition", false);
        return "form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("etudiant", etudiantService.findById(id));
        model.addAttribute("edition", true);
        return "form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Etudiant etudiant,
                       @RequestParam(defaultValue = "false") boolean edition) {
        if (edition) {
            etudiantService.update(etudiant);
        } else {
            etudiantService.save(etudiant);
        }
        return "redirect:/etudiants";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        etudiantService.deleteById(id);
        return "redirect:/etudiants";
    }
}
