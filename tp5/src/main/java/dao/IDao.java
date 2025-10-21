package dao;

import java.util.List;

/**
 * Interface générique pour les opérations CRUD
 * Utilise un type générique T pour la réutilisabilité
 * Pattern DAO (Data Access Object) pour séparer la logique métier de la persistance
 * @author Mohamed Fatihe
 * @param <T> Type de l'entité manipulée
 */
public interface IDao<T> {
    
    // Crée une nouvelle entité dans la base de données
    boolean create(T o);
    
    // Supprime une entité existante
    boolean delete(T o);
    
    // Met à jour une entité existante
    boolean update(T o);
    
    // Recherche une entité par son ID
    T findById(int id);
    
    // Récupère toutes les entités de ce type
    List<T> findAll();
}