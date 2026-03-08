package org.example.autowiring.ambuigty;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class CompanyConfiguration {

    @Bean
//    @Primary
    public Employee emp1(){
        Employee e = new Employee();
        e.setId(5);
        e.setName("Gosling");
        return e;
    }

    @Bean
    @Primary
    public Employee emp2(){
        Employee e = new Employee();
        e.setId(3);
        e.setName("Avinash");
        return e;
    }

    @Bean
    public Company company1(){
        Company c = new Company();
        c.setComName("MasterCard");
        c.setLocation("Pune");
        return c;
    }

    @Bean
//    @Primary
    public Company company2(){
        Company c = new Company();
        c.setComName("MyTread");
        c.setLocation("Beed");
        return c;
    }
}
