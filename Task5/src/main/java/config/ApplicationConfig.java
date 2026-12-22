package config;

import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;
import javax.sql.DataSource;
import com.zaxxer.hikari.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.core.io.ClassPathResource;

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
    public JdbcTemplate jdbcTemplate(DataSource db) {
        var schema = new ClassPathResource("sql/schema.sql");
        new ResourceDatabasePopulator(schema).execute(db);
        return new JdbcTemplate(db);
    }
}
