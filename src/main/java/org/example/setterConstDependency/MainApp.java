package org.example.setterConstDependency;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        /// xml based Dependency Injection (Setter)
//        ApplicationContext context = new ClassPathXmlApplicationContext("setterDI.xml");
//        Customer customer = context.getBean("customer", Customer.class);
//        System.out.println(customer);

        /// xml based DI (Constructor)
//        ApplicationContext context2 = new ClassPathXmlApplicationContext("setterDI.xml");
//        Customer customer2 = context2.getBean("customer1", Customer.class);
//        System.out.println(customer2);

        /// javaConfig based Dependency Injection (Setter)
        ApplicationContext context1 = new AnnotationConfigApplicationContext(CustomerConfigDI.class);
        Customer customer1 = context1.getBean("customer", Customer.class);
        System.out.println(customer1);

        /// javaConfig file based DI(Constructor)
        ApplicationContext context3 = new AnnotationConfigApplicationContext(CustomerConfigDI.class);
        Customer cus = context3.getBean("cus", Customer.class);
        System.out.println(cus);
    }
}
