package config;

import dao.IDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

import java.util.Map;

//@Configuration
@PropertySource("classpath:app.properties")
public class PropertyDrivenConfig {

    private final ApplicationContext context;

    public PropertyDrivenConfig(ApplicationContext context) {
        this.context = context;
    }

    @Value("${dao.target:daoProd}")
    private String target;

    @Bean(name = "dao")
    @DependsOn("propertySourcesPlaceholderConfigurer")
    public IDao selectedDao() {
        Map<String, IDao> candidates = context.getBeansOfType(IDao.class);

        // on enlève le bean alias "dao" lui-même
        candidates.remove("dao");

        IDao bean = candidates.get(target);

        if (bean == null) {
            throw new IllegalArgumentException(
                    "Implémentation inconnue : " + target + " (daoProd | dao2 | daoFile | daoApi)"
            );
        }

        return bean;
    }

    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }
}