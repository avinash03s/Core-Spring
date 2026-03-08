package org.example.autowiring.ambuigty;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class CompanyMain {

    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(CompanyConfiguration.class);
        Employee emp1 = context.getBean(Employee.class);
        System.out.println(emp1);
    }
}
