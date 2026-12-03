package fr.fms.spring_shop_jpa.business;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    /**
     * Récupère les articles enregistrés en base avec pagination.
     *
     * @param pageNumber numéro de la page (commence à 0)
     * @param pageSize nombre maximum d'articles par page
     * @return page contenant les articles et les informations de pagination
     */
    public Page<Article> getArticlesByPage(int pageNumber, int pageSize) {
        // Pageable : interface représentant les paramètres de pagination
        // PageRequest.of() : création de la demande de pagination
        // Tri par identifiant croissant : "id" correspond à l'attribut de l'entité Article
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("id").ascending());
        // findAll(Pageable) : méthode héritée de JpaRepository
        // Page : contient les articles et les informations de pagination
        Page<Article> allArticles = articleRepository.findAll(pageable);
        return allArticles;
    }

    /**
     * Recherche un article à partir de son identifiant.
     *
     * @param id identifiant de l'article
     * @return Optional contenant l'article si celui-ci existe
     */
    public Optional<Article> getArticleById(long id) {
        return articleRepository.findById(id);
    }

    /**
     * Récupère toutes les catégories enregistrées en base.
     *
     * @return liste de toutes les catégories
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    /**
     * Recherche une catégorie à partir de son identifiant.
     *
     * @param id identifiant de la catégorie
     * @return Optional contenant la catégorie si elle existe
     */
    public Optional<Category> getCategoryById(long id) {
        return categoryRepository.findById(id);
    }

    /**
     * Enregistre un nouvel article en base.
     *
     * @param article article à enregistrer
     * @return article enregistré
     */
    public Article addArticle(Article article) {
        return articleRepository.save(article);
    }

    /**
     * Supprime un article en base à partir de son identifiant.
     *
     * @param id identifiant de l'article à supprimer
     */
    public void deleteArticle(long id) {
        articleRepository.deleteById(id);
    }

    /**
     * Met à jour un article existant en base.
     *
     * @param article article à modifier
     * @return article modifié
     */
    public Article updateArticle(Article article) {
        return articleRepository.save(article);
    }

    /**
     * Enregistre une nouvelle catégorie en base.
     *
     * @param category catégorie à enregistrer
     * @return catégorie enregistrée
     */
    public Category addCategory(Category category) {
        return categoryRepository.save(category);
    }

    /**
     * Récupère tous les articles associés à une catégorie.
     *
     * @param id identifiant de la catégorie
     * @return liste des articles associés à la catégorie
     */
    public List<Article> getArticlesByCategory(long id) {
        return articleRepository.findByCategory_Id(id);
    }

    /**
     * Supprime une catégorie uniquement si elle ne contient aucun article.
     *
     * @param id identifiant de la catégorie à supprimer
     * @return true si la catégorie est supprimée, false si elle contient des articles
     */
    public boolean deleteCategory(long id) {

        // Récupération des articles associés à la catégorie
        List<Article> articles = getArticlesByCategory(id);

        // Règle métier : interdiction de supprimer une catégorie contenant des articles
        if (!articles.isEmpty()) {
            return false;
        }

        // Suppression de la catégorie
        categoryRepository.deleteById(id);
        return true;
    }

    /**
     * Met à jour une catégorie existante en base.
     *
     * @param category catégorie à modifier
     * @return catégorie modifiée
     */
    public Category updateCategory(Category category) {
        return categoryRepository.save(category);
    }

}
