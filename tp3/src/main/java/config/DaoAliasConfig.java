package config;

import dao.DaoImpl;
import dao.IDao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DaoAliasConfig {

    @Bean(name = "dao")
    public IDao daoAlias(DaoImpl target) {
        return target;
    }
}