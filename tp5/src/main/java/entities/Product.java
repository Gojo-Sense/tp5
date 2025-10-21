package entities;

// Import des annotations JPA pour la persistance
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

/**
 * Classe représentant un produit dans la base de données
 * Cette entité est mappée avec la table 'product' grâce à JPA
 * @author Mohamed Fatihe
 */
@Entity
public class Product {
    // Identifiant unique du produit (clé primaire auto-incrémentée)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    // Nom du produit
    private String name;
    
    // Prix du produit en euros
    private double price;

    // Constructeur par défaut requis par JPA
    public Product() {}

    // Setter pour le nom du produit
    public void setName(String s) {
        this.name = s;
    }

    // Setter pour le prix du produit
    public void setPrice(double v) {
        this.price = v;
    }

    // Getter pour récupérer le nom
    public String getName() {
        return this.name;
    }
    
    // Getter pour récupérer le prix
    public double getPrice() {
        return this.price;
    }
    
    // Getter pour l'ID
    public int getId() {
        return this.id;
    }
    
    // Setter pour l'ID (rarement utilisé car auto-généré)
    public void setId(int id) {
        this.id = id;
    }
}