package fr.fms.spring_shop_jpa.application;

import fr.fms.spring_shop_jpa.business.ShopService;
import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.stereotype.Component;
import org.springframework.data.domain.Page;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;


@Component
public class ShopConsole {

    // ==================== ATTRIBUTS ====================

    private final ShopService shopService;
    private final Scanner scanner = new Scanner(System.in);
    private final ArticleRepository articleRepository;

    // ================== CONSTRUCTEUR ==================

    /**
     * Injection du service métier par le constructeur.
     *
     * @param shopService service de gestion des articles et des catégories
     */
    public ShopConsole(ShopService shopService, ArticleRepository articleRepository) {
        this.shopService = shopService;
        this.articleRepository = articleRepository;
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
     * Affiche les commandes de navigation entre les pages.
     */
    private void displayPaginationMenu() {
        System.out.println("\n=== MENU DE PAGINATION ===");
        System.out.println("EXIT : Sortir de la pagination et revenir au menu principal");
        System.out.println("PREV : Afficher la page précédente");
        System.out.println("NEXT : Afficher la page suivante");
        System.out.println("PAGE : Modifier le nombre d'articles par page");
        System.out.println("MENU : Afficher le menu de pagination");
    }

    /**
     * Lance la console d'administration de la boutique.
     */
    public void start() {
        int choice;

        // Répétition du menu tant que l'utilisateur ne choisit pas de quitter
        do {
            displayMenu();
            // Récupération du choix saisi au clavier
            choice = scanner.nextInt();
            // Consommation du retour à la ligne laissé par nextInt()
            scanner.nextLine();

            // Exécution de l'action correspondant au choix
            switch (choice) {
                case 1:
                    displayAllArticles();
                    break;
                case 2:
                    displayArticlesByPage();
                    break;
                case 3:
                    addArticle();
                    break;
                case 4:
                    displayArticle();
                    break;
                case 5:
                    deleteArticle();
                    break;
                case 6:
                    updateArticle();
                    break;
                case 7:
                    addCategory();
                    break;
                case 8:
                    displayCategory();
                    break;
                case 9:
                    deleteCategory();
                    break;
                case 10:
                    updateCategory();
                    break;
                case 11:
                    displayArticlesByCategory();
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
    private void displayAllArticles() {

        System.out.println("\n=== LISTE DES ARTICLES ===");
        displayArticles(shopService.getAllArticles());
    }

    /**
     * Affiche les articles avec pagination et permet de naviguer entre les différentes pages.
     */
    private void displayArticlesByPage() {

        // Paramètres de pagination par défaut
        int pageNumber = 0;
        int pageSize = 5;
        String choice;

        displayPaginationMenu();

        do {
            // Récupération de la page demandée depuis la couche métier
            Page<Article> articles = shopService.getArticlesByPage(pageNumber, pageSize);

            // getContent() : récupération de la liste des articles de la page
            displayArticles(articles.getContent());

            // getNumber() : index de la page actuelle (commence à 0)
            // getTotalPages() : nombre total de pages
            System.out.println("Page " + (articles.getNumber() + 1)
                    + " sur " + articles.getTotalPages());

            // Récupération de la commande saisie au clavier
            System.out.print("Votre choix dans le menu pagination : ");
            choice = scanner.next().toUpperCase();

            switch (choice) {
                case "NEXT":
                    // Vérification de l'existence d'une page suivante
                    if (articles.hasNext()) {
                        pageNumber++;
                    } else {
                        System.out.println("Vous êtes sur la dernière page.");
                    }
                    break;

                case "PREV":
                    // Vérification de l'existence d'une page précédente
                    if (articles.hasPrevious()) {
                        pageNumber--;
                    } else {
                        System.out.println("Vous êtes sur la première page.");
                    }
                    break;

                case "MENU":
                    // Réaffichage du menu de pagination
                    displayPaginationMenu();
                    break;

                case "PAGE":
                    System.out.print("Nombre d'articles par page : ");
                    int newPageSize = scanner.nextInt();

                    // Vérification de la validité du nombre saisi
                    if (newPageSize > 0) {
                        pageSize = newPageSize;
                        // Retour à la première page après le changement de taille
                        pageNumber = 0;
                    } else {
                        System.out.println("Le nombre d'articles doit être supérieur à 0.");
                    }
                    break;

                case "EXIT":
                    break;

                default:
                    System.out.println("Choix indisponible.");
            }

        } while (!choice.equals("EXIT"));
    }

    /**
     * Affiche une liste d'articles sous forme de tableau.
     * Méthode commune aux affichages avec et sans pagination.
     *
     * @param articles liste des articles à afficher
     */
    private void displayArticles(List<Article> articles) {

        // Affichage de l'en-tête du tableau
        // %s : chaîne de caractères
        // %-10s : alignement à gauche sur 10 caractères minimum
        // %n : retour à la ligne
        System.out.println("-".repeat(104));
        System.out.printf("%-10s %-40s %-20s %10s %-20s%n",
                "ID", "DESCRIPTION", "MARQUE", "PRIX", "CATEGORIE");
        System.out.println("-".repeat(104));

        // Affichage des articles
        // %d : nombre entier
        // %10.2f : nombre décimal aligné à droite avec 2 décimales
        for (Article article : articles) {

            // Opérateur ternaire : vérification de l'existence d'une catégorie
            // pour éviter une NullPointerException
            System.out.printf("%-10d %-40s %-20s %10.2f %-20s%n",
                    article.getId(),
                    article.getName(),
                    article.getBrand(),
                    article.getPrice(),
                    article.getCategory() != null
                            ? article.getCategory().getName()
                            : "Sans catégorie");
        }
    }

    /**
     * Permet de saisir les informations d'un nouvel article et de l'enregistrer en base.
     */
    private void addArticle() {
        System.out.println("\n=== AJOUT D'UN ARTICLE ===");

        // Affichage des catégories disponibles
        System.out.println("Catégories disponibles : ");
        for (Category category : shopService.getAllCategories()) {
            System.out.println(category.getId() + " - " + category.getName());
        }

        // Sélection de la catégorie
        System.out.print("Identifiant de la catégorie : ");
        long categoryId = scanner.nextLong();
        scanner.nextLine();

        // Recherche de la catégorie sélectionnée
        Optional<Category> optionalCategory = shopService.getCategoryById(categoryId);

        // Vérification de l'existence de la catégorie
        if (optionalCategory.isEmpty()) {
            System.out.println("Catégorie introuvable.");
            return;
        }

        Category category = optionalCategory.get();

        // Saisie des informations de l'article
        System.out.print("Nom de l'article : ");
        String name = scanner.nextLine();

        System.out.print("Marque : ");
        String brand = scanner.nextLine();

        System.out.print("Prix (utiliser une virgule pour les décimales, ex : 160,50) : ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        // Création de l'objet Article à partir des informations saisies
        Article newArticle = new Article(name, brand, price, category);
        // Enregistrement de l'article via la couche métier
        shopService.addArticle(newArticle);

        System.out.println("L'article a bien été créé.");
    }

    /**
     * Recherche et affiche un article à partir de son identifiant.
     *
     * @return Optional contenant l'article recherché s'il existe
     */
    private Optional<Article> displayArticle() {
        System.out.println("\n=== RECHERCHE D'UN ARTICLE ===");

        System.out.print("Identifiant de l'article : ");
        long id = scanner.nextLong();
        scanner.nextLine();

        // Recherche de l'article
        Optional<Article> optionalArticle = shopService.getArticleById(id);

        // Vérification de l'existence de l'article
        if (optionalArticle.isEmpty()) {
            System.out.println("Article introuvable.");
        } else {
            displayArticles(List.of(optionalArticle.get()));
        }

        return optionalArticle;
    }

    /**
     * Recherche et supprime un article à partir de son identifiant après confirmation de l'utilisateur.
     */
    private void deleteArticle() {

        // Recherche et affichage de l'article à supprimer
        Optional<Article> optionalArticle = displayArticle();

        // Arrêt de la méthode si l'article n'existe pas
        if (optionalArticle.isEmpty()) {
            return;
        }

        // Confirmation de la suppression
        System.out.print("Voulez-vous supprimer cet article ? (YES/NO) : ");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("YES")) {
            shopService.deleteArticle(optionalArticle.get().getId());
            System.out.println("L'article a bien été supprimé.");
        } else {
            System.out.println("Suppression annulée.");
        }
    }
    /**
     * Recherche et modifie un article à partir de son identifiant
     * après confirmation de l'utilisateur.
     */
    private void updateArticle() {

        // Recherche et affichage de l'article à modifier
        Optional<Article> optionalArticle = displayArticle();

        // Arrêt de la méthode si l'article n'existe pas
        if (optionalArticle.isEmpty()) {
            return;
        }

        // Confirmation de la modification
        System.out.print("Voulez-vous modifier cet article ? (YES/NO) : ");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("YES")) {

            // Récupération de l'article existant
            Article article = optionalArticle.get();

            // Saisie des nouvelles informations
            System.out.print("Nouveau nom : ");
            String name = scanner.nextLine();

            System.out.print("Nouvelle marque : ");
            String brand = scanner.nextLine();

            System.out.print("Nouveau prix (utiliser une virgule pour les décimales) : ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            // Affichage des catégories disponibles
            System.out.println("Catégories disponibles : ");
            for (Category category : shopService.getAllCategories()) {
                System.out.println(category.getId() + " - " + category.getName());
            }

            // Sélection de la catégorie
            System.out.print("Identifiant de la catégorie : ");
            long categoryId = scanner.nextLong();
            scanner.nextLine();

            // Recherche et vérification de la catégorie
            Optional<Category> optionalCategory = shopService.getCategoryById(categoryId);

            if (optionalCategory.isEmpty()) {
                System.out.println("Catégorie introuvable. Modification annulée.");
                return;
            }

            // Modification des attributs de l'article
            article.setName(name);
            article.setBrand(brand);
            article.setPrice(price);
            article.setCategory(optionalCategory.get());

            // Enregistrement des modifications en base
            shopService.updateArticle(article);

            System.out.println("L'article a bien été modifié.");

        } else {
            System.out.println("Modification annulée.");
        }
    }

    /**
     * Permet de saisir les informations d'une nouvelle catégorie et de l'enregistrer en base.
     */
    private void addCategory() {
        System.out.println("\n=== AJOUT D'UNE CATEGORIE ===");

        // Saisie des informations de la catégorie
        System.out.print("Nom de la catégorie : ");
        String name = scanner.nextLine();

        // Création de l'objet Category à partir des informations saisies
        Category newCategory = new Category(name);
        // Enregistrement de la catégorie via la couche métier
        shopService.addCategory(newCategory);

        System.out.println("La catégorie a bien été créée.");
    }

    /**
     * Recherche et affiche une catégorie à partir de son identifiant.
     *
     * @return Optional contenant la catégorie recherchée si elle existe
     */
    private Optional<Category> displayCategory() {
        System.out.println("\n=== RECHERCHE D'UNE CATEGORIE ===");

        System.out.print("Identifiant de la catégorie : ");
        long id = scanner.nextLong();
        scanner.nextLine();

        // Recherche de la catégorie
        Optional<Category> optionalCategory = shopService.getCategoryById(id);

        // Vérification de l'existence de la catégorie
        if (optionalCategory.isEmpty()) {
            System.out.println("Catégorie introuvable.");
        } else {
            Category category = optionalCategory.get();
            System.out.println("ID : " + category.getId());
            System.out.println("Nom : " + category.getName());
        }

        return optionalCategory;
    }

    /**
     * Recherche et supprime une catégorie à partir de son identifiant après confirmation de l'utilisateur.
     */
    private void deleteCategory() {

        // Recherche et affichage de la catégorie à supprimer
        Optional<Category> optionalCategory = displayCategory();

        // Arrêt de la méthode si la catégorie n'existe pas
        if (optionalCategory.isEmpty()) {
            return;
        }

        // Confirmation de la suppression
        System.out.print("Voulez-vous supprimer cette catégorie ? (YES/NO) : ");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("YES")) {

            // Appel du service métier et récupération du résultat
            boolean deleted = shopService.deleteCategory(optionalCategory.get().getId());

            // Affichage du résultat de la suppression
            if (deleted) {
                System.out.println("La catégorie a bien été supprimée.");
            } else {
                System.out.println("Impossible de supprimer cette catégorie : elle contient des articles.");
            }

        } else {
            System.out.println("Suppression annulée.");
        }
    }

    /**
     * Recherche et modifie une catégorie à partir de son identifiant après confirmation de l'utilisateur.
     */
    private void updateCategory() {

        // Recherche et affichage de la catégorie à modifier
        Optional<Category> optionalCategory = displayCategory();

        // Arrêt de la méthode si la catégorie n'existe pas
        if (optionalCategory.isEmpty()) {
            return;
        }

        // Confirmation de la modification
        System.out.print("Voulez-vous modifier cette catégorie ? (YES/NO) : ");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("YES")) {

            // Récupération de la catégorie existante
            Category category = optionalCategory.get();

            // Saisie des nouvelles informations
            System.out.print("Nouveau nom : ");
            String name = scanner.nextLine();

            // Modification des attributs de la catégorie
            category.setName(name);

            // Enregistrement des modifications en base
            shopService.updateCategory(category);

            System.out.println("La catégorie a bien été modifiée.");

        } else {
            System.out.println("Modification annulée.");
        }
    }

    /**
     * Affiche dans la console tous les articles enregistrés en base pour une catégorie donnée.
     */
    private void displayArticlesByCategory() {

        // Recherche et affichage de la catégorie
        Optional<Category> optionalCategory = displayCategory();

        // Arrêt de la méthode si la catégorie n'existe pas
        if (optionalCategory.isEmpty()) {
            return;
        }
        Category category = optionalCategory.get();

        // Affichage des articles associés à la catégorie

        System.out.println("\n=== LISTE DES ARTICLES POUR LA CATEGORIE : " + category.getName() + " ===");
        displayArticles(shopService.getArticlesByCategory(category.getId()));

    }
}
