package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Interface de gestion de la persistance des articles.
 * Les opérations CRUD sont fournies par Spring Data JPA.
 */
public interface ArticleRepository extends JpaRepository<Article, Long>{

    /**
     * Recherche les articles correspondant à une marque.
     *
     * @param brand marque recherchée
     * @return liste des articles correspondant à la marque
     */
    List<Article> findByBrand(String brand);

    /**
     * Recherche les articles dont la marque contient un mot-clé.
     *
     * @param brand mot-clé recherché
     * @return liste des articles correspondants
     */
    List<Article> findByBrandContains(String brand);

    /**
     * Recherche les articles correspondant à une marque et à un prix précis.
     *
     * @param brand marque recherchée
     * @param price prix recherché
     * @return liste des articles correspondants
     */
    List<Article> findByBrandAndPrice(String brand, double price);

    /**
     * Recherche les articles correspondant à une marque et dont le prix est supérieur au prix indiqué.
     *
     * @param brand marque recherchée
     * @param price prix minimum (exclu)
     * @return liste des articles correspondants
     */
    List<Article> findByBrandAndPriceGreaterThan(String brand, double price);

    /**
     * Recherche les articles dont la marque contient un mot-clé et dont le prix est supérieur au prix indiqué.
     *
     * @param kw mot-clé recherché
     * @param price prix minimum (exclu)
     * @return liste des articles correspondants
     */
    @Query("select A from Article A where A.brand like %:x% and A.price > :y")
    List<Article> searchArticles(@Param("x") String kw, @Param("y") double price);

    /**
     * Recherche les articles dont la marque contient un mot-clé et dont le prix est supérieur au prix indiqué.
     *
     * @param brand mot-clé recherché
     * @param price prix minimum (exclu)
     * @return liste des articles correspondants
     */
    List<Article> findByBrandContainsAndPriceGreaterThan(String brand, double price);

    /**
     * Recherche tous les articles appartenant à une catégorie.
     *
     * @param id identifiant de la catégorie
     * @return liste des articles de la catégorie
     */
    List<Article> findByCategory_Id(Long id);

    /**
     * Recherche les articles dont le nom contient un mot-clé.
     *
     * @param name mot-clé recherché
     * @return liste des articles correspondants
     */
    List<Article> findByNameContains(String name);

    /**
     * Recherche les articles dont la marque et le nom
     * contiennent les mots-clés indiqués.
     *
     * @param brand mot-clé recherché dans la marque
     * @param name mot-clé recherché dans le nom
     * @return liste des articles correspondants
     */
    List<Article> findByBrandContainsAndNameContains(String brand, String name);

    /**
     * Recherche tous les articles dans une fourchette de prix.
     *
     * @param minPrice prix minimum inclus
     * @param maxPrice prix maximum inclus
     * @return liste des articles correspondants
     */
    List<Article> findByPriceBetween(double minPrice, double maxPrice);

    List<Article> id(long id);
}
