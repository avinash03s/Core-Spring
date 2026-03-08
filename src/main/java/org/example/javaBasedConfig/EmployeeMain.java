package org.example.javaBasedConfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmployeeMain {

    public static void main(String[] args) {

        /// Java Based Configuration
        ApplicationContext context = new AnnotationConfigApplicationContext(JavaBasedConfiguration.class);
        Employee emp1 = context.getBean("emp1Bean", Employee.class);
        Employee emp2 = context.getBean("emp2Bean", Employee.class);
        Employee emp3 = context.getBean("emp3Bean", Employee.class);

        List<Employee> list = new ArrayList<>(Arrays.asList(emp1, emp2, emp3));
        for (Employee e : list) {
            System.out.println(e);
        }
        System.out.println("----------------------------------------------------------------------------");

        /// xml Based Configuration
        ApplicationContext context1 = new ClassPathXmlApplicationContext("empConfig.xml");
        Employee ob1 = context1.getBean("emp1",Employee.class);
        System.out.println(ob1);
    }
}
