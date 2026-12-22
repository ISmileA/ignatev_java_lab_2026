package config;

import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;
import javax.sql.DataSource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.core.io.ClassPathResource;

@Configuration
@ComponentScan("course")
@PropertySource("application.properties")
public class ApplicationConfig {
    @Bean
    public DataSource dataSource(Environment env) {
        var db = new DriverManagerDataSource();
        db.setDriverClassName(env.getRequiredProperty("db.driver-class-name"));
        db.setUrl(env.getRequiredProperty("db.url"));
        db.setUsername(env.getRequiredProperty("db.username"));
        db.setPassword(env.getRequiredProperty("db.password"));
        return db;
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource db) {
        var schema = new ClassPathResource("sql/schema.sql");
        new ResourceDatabasePopulator(schema).execute(db);
        return new JdbcTemplate(db);
    }
}
