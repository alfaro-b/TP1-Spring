package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.application.ShopConsole;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

	// ==================== ATTRIBUTS ====================

	private final ShopConsole shopConsole;

	// ================== CONSTRUCTEUR ==================

	/**
	 * Injection de la console d'administration par le constructeur.
	 *
	 * @param shopConsole console d'administration de la boutique
	 */
    public SpringShopJpaApplication(ShopConsole shopConsole) {
        this.shopConsole = shopConsole;
    }

	// ===================== METHODES =====================

	public static void main(String[] args) {
		SpringApplication.run(SpringShopJpaApplication.class, args);
	}

	/**
	 * Point de lancement de l'application console après l'initialisation du contexte Spring.
	 *
	 * @param args arguments de la ligne de commande
	 */
	@Override
	public void run(String... args) throws Exception {
		shopConsole.displayAllArticles();
	}
}
