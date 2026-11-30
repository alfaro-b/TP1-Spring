package fr.fms.spring_shop_jpa.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Entité représentant une catégorie d'articles de la boutique.
 */
@Entity
public class Category {

    // ==================== ATTRIBUTS ====================

    // Clé primaire générée automatiquement par la base de données
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    // ================== CONSTRUCTEURS ==================

    /**
     * Constructeur sans argument nécessaire à JPA.
     */
    public Category() {
    }

    /**
     * Crée une catégorie sans renseigner son identifiant, celui-ci étant généré automatiquement.
     *
     * @param name nom de la catégorie
     */
    public Category(String name) {
        this.name = name;
    }

    // ==================== ACCESSEURS ====================

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // ===================== METHODES =====================

    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}