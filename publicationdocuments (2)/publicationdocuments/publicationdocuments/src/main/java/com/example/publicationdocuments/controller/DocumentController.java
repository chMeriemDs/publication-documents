package com.example.publicationdocuments.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.publicationdocuments.model.Auteur;
import com.example.publicationdocuments.model.Categorie;
import com.example.publicationdocuments.model.Document;
import com.example.publicationdocuments.service.AuteurService;
import com.example.publicationdocuments.service.CategorieService;
import com.example.publicationdocuments.service.DocumentService;

@Controller
@RequestMapping("/documents")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @Autowired
    private AuteurService auteurService;

    @Autowired
    private CategorieService categorieService;

    // Afficher la liste des documents
    @GetMapping
    public String listDocuments(Model model) {
        model.addAttribute("documents", documentService.findAll());
        return "documents/list";
    }

// Formulaire pour rechercher des documents
    @GetMapping("/search")
    public String searchDocuments(@RequestParam(required = false) String motCle,
            @RequestParam(required = false) String titre,
            @RequestParam(required = false) String auteur,
            @RequestParam(required = false) String theme,
            Model model) {
        // Appeler le service pour effectuer la recherche avec les paramètres fournis
        List<Document> documents = documentService.searchDocuments(motCle, titre, auteur, theme);

        // Ajouter les résultats de la recherche à l'attribut "documents"
        model.addAttribute("documents", documents);

        // Ajouter un message si aucun document n'est trouvé
        if (documents.isEmpty()) {
            model.addAttribute("message", "Aucun document trouvé pour les critères de recherche donnés.");
        }

        // Ajouter les autres éléments nécessaires pour le formulaire de recherche (optionnel)
        model.addAttribute("auteurs", auteurService.findAll());
        model.addAttribute("categories", categorieService.getAllCategories("asc"));

        return "documents/list";
    }

    // Formulaire pour créer un nouveau document
    @GetMapping("/new")
    public String createDocumentForm(Model model) {
        model.addAttribute("document", new Document());
        model.addAttribute("auteurs", auteurService.findAll());
        model.addAttribute("categories", categorieService.getAllCategories("asc"));
        return "documents/new";
    }

    // Enregistrer un nouveau document
    @PostMapping
    public String saveDocument(@ModelAttribute Document document,
            @RequestParam("auteur.id") Long auteurId,
            @RequestParam("categorie.id") Long categorieId,
            @RequestParam("file") MultipartFile file) throws IOException {
        // Récupérer l'auteur et la catégorie
        Auteur auteur = auteurService.findById(auteurId);
        Categorie categorie = categorieService.getCategorieById(categorieId);

        if (auteur != null && categorie != null) {
            document.setAuteur(auteur);
            document.setCategorie(categorie);
            document.setDatePublication(LocalDate.now()); // Définir la date de publication à la date actuelle

            // Si un fichier est téléchargé, l'enregistrer sur le serveur
            if (!file.isEmpty()) {
                // Définir le répertoire d'upload
                String uploadDir = "uploads/";

                // Créer le répertoire si nécessaire
                Path path = Paths.get(uploadDir);
                if (!Files.exists(path)) {
                    Files.createDirectories(path);
                }

                // Générer un nom de fichier unique (par exemple, ajouter un timestamp)
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = path.resolve(fileName);

                // Copier le fichier dans le répertoire d'upload
                Files.copy(file.getInputStream(), filePath);

                // Enregistrer le chemin du fichier dans la base de données
                document.setCheminFichier(filePath.toString());
            }

            documentService.save(document); // Sauvegarder le document dans la base de données
            return "redirect:/documents"; // Rediriger vers la liste des documents après l'enregistrement
        } else {
            return "redirect:/documents/new?error=invalid"; // Redirection avec message d'erreur
        }
    }

    // Supprimer un document
    @GetMapping("/delete/{id}")
    public String deleteDocument(@PathVariable Long id) {
        documentService.deleteById(id);
        return "redirect:/documents"; // Rediriger vers la liste des documents après la suppression
    }

    // Formulaire pour éditer un document existant
    @GetMapping("/edit/{id}")
    public String editDocumentForm(@PathVariable Long id, Model model) {
        Document document = documentService.findById(id);
        if (document == null) {
            return "redirect:/documents?error=documentNotFound"; // Gérer le cas où le document n'existe pas
        }
        model.addAttribute("document", document);
        model.addAttribute("auteurs", auteurService.findAll());
        model.addAttribute("categories", categorieService.getAllCategories("asc"));
        return "documents/edit";
    }

    // Mise à jour d'un document
    @PostMapping("documents/update/{id}")
    public String updateDocument(@PathVariable Long id,
            @ModelAttribute Document document,
            @RequestParam("auteur.id") Long auteurId,
            @RequestParam("categorie.id") Long categorieId,
            @RequestParam("file") MultipartFile file) throws IOException {
        Document existingDocument = documentService.findById(id);
        if (existingDocument == null) {
            return "redirect:/documents?error=documentNotFound"; // Gérer le cas où le document n'existe pas
        }

        // Mettre à jour les informations du document
        existingDocument.setTitre(document.getTitre());
        existingDocument.setContenu(document.getContenu());
        existingDocument.setTypeFichier(document.getTypeFichier());
        existingDocument.setResume(document.getResume());
        existingDocument.setMotCle(document.getMotCle());

        // Récupérer l'auteur et la catégorie
        Auteur auteur = auteurService.findById(auteurId);
        Categorie categorie = categorieService.getCategorieById(categorieId);

        if (auteur != null && categorie != null) {
            existingDocument.setAuteur(auteur);
            existingDocument.setCategorie(categorie);

            // Si un fichier est téléchargé, mettre à jour le fichier
            if (!file.isEmpty()) {
                // Définir le répertoire d'upload
                String uploadDir = "uploads/";

                // Créer le répertoire si nécessaire
                Path path = Paths.get(uploadDir);
                if (!Files.exists(path)) {
                    Files.createDirectories(path);
                }

                // Générer un nom de fichier unique
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = path.resolve(fileName);

                // Copier le fichier dans le répertoire d'upload
                Files.copy(file.getInputStream(), filePath);

                // Enregistrer le chemin du fichier dans la base de données
                existingDocument.setCheminFichier(filePath.toString());
            }

            documentService.save(existingDocument);
            return "redirect:/documents"; // Rediriger vers la liste après la mise à jour
        } else {
            return "redirect:/documents/edit/" + id + "?error=invalid"; // Rediriger avec message d'erreur
        }
    }
}
