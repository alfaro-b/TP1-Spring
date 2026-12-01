package fr.fms.spring_shop_jpa.application;

import fr.fms.spring_shop_jpa.business.ShopService;
import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.stereotype.Component;

import java.util.Scanner;


@Component
public class ShopConsole {

    // ==================== ATTRIBUTS ====================

    private final ShopService shopService;
    private final Scanner scanner = new Scanner(System.in);

    // ================== CONSTRUCTEUR ==================

    /**
     * Injection du service métier par le constructeur.
     *
     * @param shopService service de gestion des articles et des catégories
     */
    public ShopConsole(ShopService shopService) {
        this.shopService = shopService;
    }

    // ===================== METHODES =====================

    /**
     * Affiche le menu d'administration de la boutique.
     */
    private void displayMenu() {
        System.out.println("\nBienvenue dans notre application de gestion d'articles !");
        System.out.println("1 : Afficher tous les articles sans pagination");
        System.out.println("2 : Afficher tous les articles avec pagination");
        System.out.println("********************************");
        System.out.println("3 : Ajouter un article");
        System.out.println("4 : Afficher un article");
        System.out.println("5 : Supprimer un article");
        System.out.println("6 : Modifier un article");
        System.out.println("********************************");
        System.out.println("7 : Ajouter une catégorie");
        System.out.println("8 : Afficher une catégorie");
        System.out.println("9 : Supprimer une catégorie");
        System.out.println("10 : Mettre à jour une catégorie");
        System.out.println("11 : Afficher tous les articles d'une catégorie");
        System.out.println("********************************");
        System.out.println("12 : Sortir du programme");
        System.out.print("Votre choix : ");
    }

    /**
     * Lance la console d'administration de la boutique.
     */
    public void start() {
        int choice;

        do {
            displayMenu();
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    displayAllArticles();
                    break;
                case 12:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Option indisponible.");
            }

        } while (choice != 12);
    }

    /**
     * Affiche dans la console tous les articles enregistrés en base.
     */
    public void displayAllArticles() {

        System.out.println("\n=== LISTE DES ARTICLES ===");

        System.out.println("-".repeat(104));

        System.out.printf("%-10s %-40s %-20s %10s %-20s%n",
                "ID", "DESCRIPTION", "MARQUE", "PRIX", "CATEGORIE");

        System.out.println("-".repeat(104));
        for (Article article : shopService.getAllArticles()) {

            System.out.printf("%-10d %-40s %-20s %10.2f %-20s%n",
                    article.getId(),
                    article.getName(),
                    article.getBrand(),
                    article.getPrice(),
                    article.getCategory() != null
                            ? article.getCategory().getName()
                            : "Sans catégorie");
        }
        System.out.println("-".repeat(104));
    }
}
