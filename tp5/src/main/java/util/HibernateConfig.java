package util;

// Imports pour la configuration Spring et Hibernate
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import javax.sql.DataSource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import java.util.Properties;

/**
 * Classe de configuration Spring pour Hibernate
 * Gère la connexion à la base de données et la SessionFactory
 * @author Mohamed Fatihe
 */
@Configuration
@ComponentScan(basePackages = {"dao", "entities", "metier"})
@EnableTransactionManagement  // Active la gestion des transactions
@PropertySource("classpath:application.properties")  // Charge les propriétés depuis le fichier
public class HibernateConfig {

    // Propriétés injectées depuis application.properties
    @Value("${spring.datasource.driver-class-name}")
    private String driverClassName;

    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    @Value("${spring.jpa.properties.hibernate.dialect}")
    private String hibernateDialect;

    @Value("${spring.jpa.hibernate.ddl-auto}")
    private String hibernateDdlAuto;

    @Value("${spring.jpa.show-sql}")
    private String showSql;

    @Value("${spring.jpa.properties.hibernate.format_sql}")
    private String formatSql;

    /**
     * Configuration de la source de données (DataSource)
     * Utilise DriverManagerDataSource pour une connexion simple à MySQL
     * @return DataSource configurée
     */
    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        // Configuration des paramètres de connexion
        dataSource.setDriverClassName(driverClassName);
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        return dataSource;
    }

    /**
     * Configuration de la SessionFactory Hibernate
     * C'est le bean principal qui gère les sessions de base de données
     * @return LocalSessionFactoryBean configuré
     */
    @Bean
    public LocalSessionFactoryBean sessionFactory() {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource());  // Liaison avec la DataSource
        sessionFactory.setPackagesToScan("entities");  // Scan du package entities pour les entités JPA

        // Configuration des propriétés Hibernate
        Properties hibernateProperties = new Properties();
        hibernateProperties.put("hibernate.dialect", hibernateDialect);  // Dialecte MySQL
        hibernateProperties.put("hibernate.hbm2ddl.auto", hibernateDdlAuto);  // Création auto des tables
        hibernateProperties.put("hibernate.show_sql", showSql);  // Afficher les requêtes SQL
        hibernateProperties.put("hibernate.format_sql", formatSql);  // Formater les requêtes SQL

        sessionFactory.setHibernateProperties(hibernateProperties);
        return sessionFactory;
    }

    /**
     * Gestionnaire de transactions Hibernate
     * Gère automatiquement les transactions avec @Transactional
     * @return HibernateTransactionManager configuré
     */
    @Bean
    public HibernateTransactionManager transactionManager() {
        HibernateTransactionManager txManager = new HibernateTransactionManager();
        txManager.setSessionFactory(sessionFactory().getObject());
        return txManager;
    }
}