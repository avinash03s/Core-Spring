package org.example.firstProgram;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StudentMain {

    public static void main(String[] args) {

        /// xml based Configuration
        ApplicationContext context = new ClassPathXmlApplicationContext("studentConfig.xml");
        Student std1 = context.getBean("std1", Student.class);
        Student std2 = context.getBean("std2", Student.class);
        Student std3 = context.getBean("std3", Student.class);

        List<Student> list = new ArrayList<>(Arrays.asList(std1, std2, std3));
        for (Student s :list){
            System.out.println(s);
        }
        System.out.println("---------------------------------------------------------------------");

        /// Java Based Configuration

        ApplicationContext context1 = new AnnotationConfigApplicationContext(JavaBasedStdConfiguration.class);
        Student s1 = context1.getBean("s1", Student.class);
        System.out.println(s1);
    }
}
