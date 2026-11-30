package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface de gestion de la persistance des catégories.
 * Les opérations CRUD sont fournies par Spring Data JPA.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

}