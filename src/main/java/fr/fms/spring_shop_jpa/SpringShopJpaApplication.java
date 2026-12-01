package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;

import java.util.Optional;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

	// ==================== ATTRIBUTS ====================

	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

	// ================== CONSTRUCTEUR ==================

	/**
	 * Injection des repositories par le constructeur.
	 *
	 * @param articleRepository repository des articles
	 * @param categoryRepository repository des catégories
	 */
	public SpringShopJpaApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
	}

	// ===================== METHODES =====================

	public static void main(String[] args) {
		SpringApplication.run(SpringShopJpaApplication.class, args);
	}

	/**
	 * Exécute les premiers essais après l'initialisation du contexte Spring.
	 *
	 * @param args arguments de la ligne de commande
	 */
	@Override
	public void run(String... args) throws Exception {
		// Enregistrement d'une catégorie
//		categoryRepository.save(new Category("Smartphone"));
		// Enregistrement d'un article
//		articleRepository.save(new Article("GalaxyS42", "Samsung", 1000));
//		articleRepository.save(new Article("Iphone 28,5 Perfect Pro Max Super", "Apple", 1000));

		// Recherche par marque exacte
//		System.out.println("=== Recherche par marque ===");
//		for (Article article : articleRepository.findByBrand("Samsung")) {
//			System.out.println(article);
//		}

		// Recherche par marque contenant un mot-clé
//		System.out.println("=== Recherche partielle ===");
//		for (Article article : articleRepository.findByBrandContains("sung")) {
//			System.out.println(article);
//		}

		// Recherche par marque et prix exact
//		System.out.println("=== Recherche par marque et prix ===");
//		for (Article article : articleRepository.findByBrandAndPrice("Samsung", 1000)) {
//			System.out.println(article);
//		}

		// Recherche par marque et prix supérieur
//		System.out.println("=== Recherche par marque et prix supérieur ===");
//		for (Article article : articleRepository.findByBrandAndPriceGreaterThan("Samsung", 300)) {
//			System.out.println(article);
//		}

		// Recherche personnalisée avec HQL
//		System.out.println("=== Recherche avec HQL ===");
//
//		for (Article article : articleRepository.searchArticles("sung", 200)) {
//			System.out.println(article);
//		}

		// Recherche équivalente avec une méthode dérivée
//		System.out.println("=== Recherche équivalente avec findBy ===");
//
//		for (Article article : articleRepository.findByBrandContainsAndPriceGreaterThan("sung", 200)) {
//			System.out.println(article);
//		}

		// ==================== STEP 8 ====================

		// Enregistrement des catégories
//		Category smartphone = categoryRepository.save(new Category("Smartphone"));
//		Category tablet = categoryRepository.save(new Category("Tablette"));
//		Category PC = categoryRepository.save(new Category("PC"));

		// Enregistrement des articles associés aux catégories
//		articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, smartphone));
//		articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 2000, smartphone));
//		articleRepository.save(new Article("SpaceTab", "Samsung", 100, tablet));
//		articleRepository.save(new Article("ePad", "Apple", 99.99, tablet));
//		articleRepository.save(new Article("R510", "Asus", 2000, PC));
//		articleRepository.save(new Article("F2200X", "MSI", 1000, PC));

		// Recherche des articles d'une catégorie
//		System.out.println("=== Articles de la catégorie Tablette ===");
//
//		for (Article article : articleRepository.findByCategory_Id(3L)) {
//			System.out.println(article);
//		}

		// ==================== EXERCICE 1.2 ====================

		// Récupération d'un article par son identifiant
		System.out.println("=== Recherche avec findById ===");
		Optional<Article> optionalArticle = articleRepository.findById(1L);
		if (optionalArticle.isPresent()) {
			System.out.println(optionalArticle.get());
		} else {
			System.out.println("Article introuvable.");
		}

		// Récupération d'un article par son nom partiel
		System.out.println("=== Recherche avec findByNameContains ===");
		for (Article article : articleRepository.findByNameContains("Galaxy")) {
			System.out.println(article);
		}

		// Récupération de tous les articles
		System.out.println("=== Liste de tous les articles ===");
		for (Article article : articleRepository.findAll()) {
			System.out.println(article);
		}

		// ==================== EXERCICE 1.3 ====================
		// Récupération de tous les articles contenants tel nom et telle marque
		System.out.println("=== Recherche avec findByBrandContainsAndNameContains ===");
		for (Article article : articleRepository.findByBrandContainsAndNameContains("Samsung","Space")) {
			System.out.println(article);
		}

		// ==================== EXERCICE 1.4 ====================
		// Suppression d'un article à partir de l'ID
//		System.out.println("=== Suppression d'un article à partir de son ID ===");
//		articleRepository.deleteById(1L);

		// ==================== EXERCICE 1.5 ====================
		// Modification d'un article à partir de l'ID
//		System.out.println("=== Modification d'un article à partir de son ID ===");
//		Optional<Article> articleToUpdate = articleRepository.findById(2L);
//		if (articleToUpdate.isPresent()) {
//			articleToUpdate.get().setPrice(700);
//			articleRepository.save(articleToUpdate.get());
//		}

		// ==================== EXERCICE 1.6 ====================
		// Affichage des noms de catégories classés par ordre croissant
		System.out.println("=== Affichage des catégories triées par ordre croissant ===");
		for (Category category : categoryRepository.findAllByOrderByNameAsc()) {
			System.out.println(category.getName());
		}
		// Affichage des noms de catégories classés par ordre décroissant
		System.out.println("=== Affichage des catégories triées par ordre décroissant ===");
		for (Category category : categoryRepository.findAllByOrderByNameDesc()) {
			System.out.println(category.getName());
		}

		// ==================== EXERCICE 1.7 ====================
		// Récupération des articles à partir de leur prix
		System.out.println("=== Affichage des produits dont le prix est compris entre 100 et 1000 ===");
		for (Article article : articleRepository.findByPriceBetween(100, 1000)) {
			System.out.println(article.getName() + " " + article.getPrice());
		};

	}
}
