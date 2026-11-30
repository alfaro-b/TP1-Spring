package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface de gestion de la persistance des articles.
 * Les opérations CRUD sont fournies par Spring Data JPA.
 */
public interface ArticleRepository extends JpaRepository<Article, Long>{
}
