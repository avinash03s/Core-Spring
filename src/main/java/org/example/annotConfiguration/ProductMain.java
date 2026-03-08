package org.example.annotConfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ProductMain {

    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("annotation.xml");

        Product product = context.getBean("product", Product.class);
        System.out.println(product);
    }
}
