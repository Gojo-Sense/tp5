// Imports nécessaires pour tester la configuration Hibernate
import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import util.HibernateConfig;

/**
 * Classe de test pour vérifier la configuration Hibernate
 * Vérifie que la SessionFactory et le TransactionManager sont bien configurés
 * @author Mohamed Fatihe
 */
public class TestHibernate {
    public static void main(String[] args) {
        // Initialisation du contexte Spring avec notre configuration
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Test 1: Vérification de la SessionFactory
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
        if (sessionFactory != null)
            System.out.println("✓ SessionFactory is configured correctly.");
        else
            System.out.println("✗ SessionFactory not found.");

        // Test 2: Vérification du gestionnaire de transactions
        HibernateTransactionManager txManager = context.getBean(HibernateTransactionManager.class);
        if (txManager != null)
            System.out.println("✓ Transaction Manager is configured correctly.");
        else
            System.out.println("✗ Transaction Manager not found.");
    }
}