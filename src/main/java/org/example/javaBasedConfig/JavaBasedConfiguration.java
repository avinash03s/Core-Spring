package org.example.javaBasedConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaBasedConfiguration {

    @Bean(name = "emp1Bean")
    public Employee emp1() {
        Employee emp1 = new Employee();
        emp1.setId(101);
        emp1.setName("Avinash");
        emp1.setRole("Java Developer");
        return emp1;
    }

    @Bean(name = "emp2Bean")
    public Employee emp2() {
        Employee emp2 = new Employee();
        emp2.setId(101);
        emp2.setName("Tejas");
        emp2.setRole("Python Developer");
        return emp2;
    }

    @Bean(name = "emp3Bean")
    public Employee emp3() {
        Employee emp3 = new Employee();
        emp3.setId(103);
        emp3.setName("Harsh");
        emp3.setRole("Animation Maker");
        return emp3;
    }
}