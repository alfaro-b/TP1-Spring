package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.application.ShopConsole;
import fr.fms.spring_shop_jpa.application.ShopTest;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

	// ==================== ATTRIBUTS ====================

	private final ShopConsole shopConsole;
	private final ShopTest shopTest;


	// ================== CONSTRUCTEUR ==================

	/**
	 * Injection de la console et des essais par le constructeur.
	 *
	 * @param shopConsole console d'administration de la boutique
	 * @param shopTest essais du cours et de l'exercice 1
	 */
    public SpringShopJpaApplication(ShopConsole shopConsole, ShopTest shopTest) {
        this.shopConsole = shopConsole;
		this.shopTest = shopTest;

	}

	// ===================== MÉTHODES =====================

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
		// Décommenter pour exécuter les essais du cours et de l'exercice 1
		// shopTest.runTests();

		// Lancement du TP Shop en mode console
		shopConsole.start();
	}
}