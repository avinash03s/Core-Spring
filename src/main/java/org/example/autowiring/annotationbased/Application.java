package org.example.autowiring.annotationbased;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AutowiringConfig.class);
        Student std1 = context.getBean("std1", Student.class);
        System.out.println(std1);
    }
}
