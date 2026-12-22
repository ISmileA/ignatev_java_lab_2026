package config;

import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;
import javax.sql.DataSource;
import com.zaxxer.hikari.*;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.orm.jpa.*;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import java.util.Properties;

@EnableTransactionManagement
@Configuration
@ComponentScan("course")
@PropertySource("application.properties")
public class ApplicationConfig {
    @Bean
    public HikariDataSource dataSource(Environment env) {
        var pool = new HikariConfig();
        pool.setJdbcUrl(env.getRequiredProperty("db.url"));
        pool.setUsername(env.getRequiredProperty("db.username"));
        pool.setPassword(env.getRequiredProperty("db.password"));
        pool.setDriverClassName(env.getRequiredProperty("db.driver-class-name"));
        pool.setMaximumPoolSize(env.getRequiredProperty(
                "db.hikari.max-pool-size", Integer.class));
        return new HikariDataSource(pool);
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
            DataSource db, Environment env) {
        var factory = new LocalContainerEntityManagerFactoryBean();
        factory.setDataSource(db);
        factory.setPackagesToScan("course.internal.domain");
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        var settings = new Properties();
        for (String key : new String[]{"hibernate.hbm2ddl.auto",
                "hibernate.show_sql", "hibernate.format_sql"}) {
            settings.setProperty(key, env.getRequiredProperty(key));
        }
        factory.setJpaProperties(settings);
        return factory;
    }

    @Bean
    public JpaTransactionManager transactionManager(EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }
}
