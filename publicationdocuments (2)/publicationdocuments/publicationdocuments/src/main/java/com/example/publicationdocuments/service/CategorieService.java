package com.example.publicationdocuments.service;

import com.example.publicationdocuments.model.Categorie;
import com.example.publicationdocuments.repository.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieService {

    @Autowired
    private CategorieRepository categorieRepository;

    // Récupérer toutes les catégories
    public List<Categorie> getAllCategories(String order) {
        if ("desc".equalsIgnoreCase(order)) {
            return categorieRepository.findAllByOrderByThemeDesc();
        }
        return categorieRepository.findAllByOrderByThemeAsc();
    }

    // Ajouter une nouvelle catégorie
    public void addCategorie(Categorie categorie) {
        categorieRepository.save(categorie);
    }

    // Récupérer une catégorie par ID
    public Categorie getCategorieById(Long id) {
        return categorieRepository.findById(id).orElse(null);
    }

    // Mettre à jour une catégorie
    public void updateCategorie(Categorie categorie) {
        categorieRepository.save(categorie);
    }

    // Supprimer une catégorie
    public void deleteCategorie(Long id) {
        categorieRepository.deleteById(id);
    }
}