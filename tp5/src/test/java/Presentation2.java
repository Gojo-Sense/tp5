// Imports pour tester les opérations CRUD sur les produits
import dao.IDao;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

/**
 * Classe de présentation pour démontrer les opérations CRUD
 * Crée et sauvegarde un produit dans la base de données
 * @author Mohamed Fatihe
 */
public class Presentation2 {
    public static void main(String[] args) {
        // Chargement du contexte Spring
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Récupération du bean ProductDao
        IDao<Product> productDao = context.getBean(IDao.class);

        // Création d'un nouveau produit
        Product product = new Product();
        product.setName("Produit 1");  // Définition du nom
        product.setPrice(100.0);  // Définition du prix

        // Sauvegarde du produit dans la base de données
        productDao.create(product);

        // Affichage de confirmation
        System.out.println("\u2713 Produit sauvegardé : " + product.getName());
        System.out.println("Prix : " + product.getPrice() + "€");
    }
}