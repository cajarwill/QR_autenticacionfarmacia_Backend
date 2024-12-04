package com.husj.farmacia.verificacion_cruzada.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import javax.sql.DataSource;

@Configuration
@PropertySource({"classpath:application.properties"})
@EnableJpaRepositories(
)
public class DinamicaDataSource {
    @Autowired
    private Environment env;

    @Primary
    @Bean(name = "newDinamicaDataSource")
    public DataSource dinamicaDataSource(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource(
                env.getProperty("spring.datasource.primary.driver-class-name")
        );
        dataSource.setUrl(env.getProperty("spring.datasource.primary.url"));
        dataSource.setUsername(env.getProperty("spring.datasource.primary.username"));
        dataSource.setPassword(env.getProperty("spring.datasource.primary.password"));

        return dataSource;
    }

    @Bean
    public JdbcTemplate dinamicaTemplate(){
        return new JdbcTemplate(dinamicaDataSource());
    }
}
