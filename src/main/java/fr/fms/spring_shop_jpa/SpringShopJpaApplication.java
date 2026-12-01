package fr.fms.spring_shop_jpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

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
	}
}
