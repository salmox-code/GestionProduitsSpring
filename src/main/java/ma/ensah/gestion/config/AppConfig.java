package ma.ensah.gestion.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan(basePackages = {"ma.ensah.gestion.service", "ma.ensah.gestion.dao", "ma.ensah.gestion.controller"})
@EnableTransactionManagement
@Import(JpaConfig.class)
public class AppConfig {
    // Configuration principale
}