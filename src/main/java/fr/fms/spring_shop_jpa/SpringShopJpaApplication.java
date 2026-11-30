package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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
		categoryRepository.save(new Category("Smartphone"));
		// Enregistrement d'un article
		articleRepository.save(new Article("GalaxyS42", "Samsung", 1000));
	}
}
