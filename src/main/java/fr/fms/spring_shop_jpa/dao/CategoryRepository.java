package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Interface de gestion de la persistance des catégories.
 * Les opérations CRUD sont fournies par Spring Data JPA.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
    /**
     * Recherche toutes les categories triées par nom dans l'ordre croissant.
     *
     * @return liste des categories
     */
    List<Category> findAllByOrderByNameAsc();

    /**
     * Recherche toutes les categories triées par nom dans l'ordre décroissant.
     *
     * @return liste des categories
     */
    List<Category> findAllByOrderByNameDesc();
}