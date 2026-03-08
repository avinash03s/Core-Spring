package org.example.jdbcTemplete;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class SpringConfig {

    @Bean
    public DriverManagerDataSource myData(){
        DriverManagerDataSource d = new DriverManagerDataSource();
        d.setDriverClassName("org.postgresql.Driver");
        d.setUrl("jdbc:postgresql://localhost:5432/persondb");
        d.setUsername("postgres");
        d.setPassword("avinash");

        return d;
    }

//    @Bean
//    public JdbcTemplate myTem(){
//        JdbcTemplate j = new JdbcTemplate();
//        j.setDataSource(myData());
//
//        return j;
//    }

    @Bean
    public NamedParameterJdbcTemplate jTem(){
        return new NamedParameterJdbcTemplate(myData());
    }
}
