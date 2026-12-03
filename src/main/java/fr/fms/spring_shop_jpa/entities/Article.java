package fr.fms.spring_shop_jpa.entities;

import jakarta.persistence.*;

/**
 * Entité représentant un article de la boutique.
 */
@Entity
public class Article {

    // ==================== ATTRIBUTS ====================

    // Clé primaire générée automatiquement par la base de données
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String brand;
    private double price;

    @ManyToOne
    private Category category;

    // ================== CONSTRUCTEURS ==================

    /**
     * Constructeur sans argument nécessaire à JPA.
     */
    public Article() {
    }

    /**
     * Crée un article sans renseigner son identifiant, celui-ci étant généré automatiquement.
     *
     * @param name  nom de l'article
     * @param brand marque de l'article
     * @param price prix de l'article
     * @param category catégorie de l'article
     */
    public Article(String name, String brand, double price, Category category) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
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

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    // ===================== MÉTHODES =====================

    @Override
    public String toString() {
        return "Article{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                '}';
    }
}
