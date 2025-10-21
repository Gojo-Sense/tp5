package metier;

// Imports pour l'accès aux données et la configuration Spring
import dao.IDao;
import entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implémentation concrète du DAO pour l'entité Product
 * Utilise Hibernate pour les opérations de persistance
 * @Repository indique à Spring que c'est un bean de type DAO
 * @author Mohamed Fatihe
 */
@Repository
public class ProductDaoImpl implements IDao<Product> {

    // Injection de la SessionFactory par Spring
    @Autowired
    private SessionFactory sessionFactory;

    /**
     * Crée un nouveau produit dans la base de données
     * @param product Le produit à créer
     * @return true si l'opération réussit
     */
    @Override
    @Transactional
    public boolean create(Product product) {
        // Récupération de la session Hibernate courante
        Session session = sessionFactory.getCurrentSession();
        session.save(product);
        return true;
    }

    /**
     * Supprime un produit de la base de données
     * @param product Le produit à supprimer
     * @return true si l'opération réussit
     */
    @Override
    @Transactional
    public boolean delete(Product product) {
        sessionFactory.getCurrentSession().delete(product);
        return true;
    }

    /**
     * Met à jour un produit existant
     * @param product Le produit avec les nouvelles valeurs
     * @return true si l'opération réussit
     */
    @Override
    @Transactional
    public boolean update(Product product) {
        sessionFactory.getCurrentSession().update(product);
        return true;
    }

    /**
     * Recherche un produit par son identifiant
     * @param id L'identifiant du produit
     * @return Le produit trouvé ou null
     */
    @Override
    @Transactional(readOnly = true)
    public Product findById(int id) {
        return sessionFactory.getCurrentSession().get(Product.class, id);
    }

    /**
     * Récupère tous les produits de la base
     * Utilise HQL (Hibernate Query Language) pour la requête
     * @return Liste de tous les produits
     */
    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        // Requête HQL pour récupérer tous les produits
        return sessionFactory.getCurrentSession()
                .createQuery("from Product", Product.class)
                .list();
    }
}