package com.example.publicationdocuments.controller;

import com.example.publicationdocuments.model.Categorie;
import com.example.publicationdocuments.service.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/categorie")
public class CategorieController {

    @Autowired
    private CategorieService categorieService;

    // Afficher la liste des catégories
    @GetMapping
    public String getAllCategories(Model model, @RequestParam(required = false, defaultValue = "asc") String order) {
        List<Categorie> categories = categorieService.getAllCategories(order);
        model.addAttribute("categories", categories);
        model.addAttribute("order", order);
        return "categorie/list"; // Nom de la vue Thymeleaf (list.html)
    }

    // Afficher le formulaire pour ajouter une nouvelle catégorie
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("categorie", new Categorie());
        return "categorie/new"; // Nom de la vue Thymeleaf pour ajouter une catégorie (add.html)
    }

    // Ajouter une nouvelle catégorie
    @PostMapping
    public String addCategorie(@ModelAttribute Categorie categorie) {
        categorieService.addCategorie(categorie);
        return "redirect:/categorie"; // Rediriger vers la liste des catégories
    }

    // Afficher le formulaire pour modifier une catégorie
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Categorie categorie = categorieService.getCategorieById(id);
        model.addAttribute("categorie", categorie);
        return "edit"; // Nom de la vue Thymeleaf pour modifier une catégorie (edit.html)
    }

    // Modifier une catégorie
    @PostMapping("/edit/{id}")
    public String updateCategorie(@PathVariable Long id, @ModelAttribute Categorie categorie) {
        categorie.setId(id); // Assurez-vous que l'ID est mis à jour
        categorieService.updateCategorie(categorie);
        return "redirect:/categorie"; // Rediriger vers la liste des catégories
    }

    // Supprimer une catégorie
    @GetMapping("/delete/{id}")
    public String deleteCategorie(@PathVariable Long id) {
        categorieService.deleteCategorie(id);
        return "redirect:/categorie"; // Rediriger vers la liste des catégories
    }
}
