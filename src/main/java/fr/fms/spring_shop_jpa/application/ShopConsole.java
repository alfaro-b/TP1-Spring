package fr.fms.spring_shop_jpa.application;

import fr.fms.spring_shop_jpa.business.ShopService;
import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.stereotype.Component;


@Component
public class ShopConsole {

    // ==================== ATTRIBUTS ====================

    private final ShopService shopService;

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
     * Affiche dans la console tous les articles enregistrés en base.
     */
    public void displayAllArticles() {
        for (Article article: shopService.getAllArticles()) {
            System.out.println(article);
        }
    }
}
