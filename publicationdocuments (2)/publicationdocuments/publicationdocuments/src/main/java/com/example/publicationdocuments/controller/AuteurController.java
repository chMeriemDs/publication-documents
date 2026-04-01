package com.example.publicationdocuments.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.publicationdocuments.model.Auteur;
import com.example.publicationdocuments.service.AuteurService;

@Controller
@RequestMapping("/auteurs")
public class AuteurController {

    @Autowired
    private AuteurService auteurService;
    @GetMapping
    public String listAuteurs(Model model) {
        List<Auteur> auteurs = auteurService.findAll();
        model.addAttribute("auteurs", auteurs);
        return "auteurs/list";
    }

    @GetMapping("/new")
    public String createAuteurForm(Model model) {
        model.addAttribute("auteur", new Auteur());
        return "auteurs/new";
    }

    @PostMapping
    public String saveAuteur(@ModelAttribute("auteur") Auteur auteur) {
        auteurService.save(auteur);
        return "redirect:/auteurs";
    }

    @GetMapping("/edit/{id}")
    public String editAuteurForm(@PathVariable Long id, Model model) {
        Auteur auteur = auteurService.findById(id);
        model.addAttribute("auteur", auteur);
        return "auteurs/edit";
    }

    @PostMapping("/update/{id}")
    public String updateAuteur(@PathVariable Long id, @ModelAttribute("auteur") Auteur auteur) {
        auteur.setId(id);
        auteurService.save(auteur);
        return "redirect:/auteurs";
    }

    @GetMapping("/delete/{id}")
    public String deleteAuteur(@PathVariable Long id) {
        auteurService.deleteById(id);
        return "redirect:/auteurs";
    }
}
