package fr.fms.spring_shop_jpa.business;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopService {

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
    public ShopService(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    // ===================== METHODES =====================

    /**
     * Récupère tous les articles enregistrés en base.
     *
     * @return liste de tous les articles
     */
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

}
