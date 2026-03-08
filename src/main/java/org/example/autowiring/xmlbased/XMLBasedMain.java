package org.example.autowiring.xmlbased;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XMLBasedMain {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("autowireing.xml");
        Student bean = context.getBean(Student.class);
        System.out.println(bean);
    }
}

/// autowire="byName" same name as filed name (Setter DI)
/// autowire="byType" check this type filed present or not (Setter DI)
/// autowire="constructor" (Constructor DI)
/// autowire-candidate="false" - this used to solve ambiguity (this use with both Setter and Constructor DI)


