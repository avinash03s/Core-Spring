package org.example.autowiring.annotationbased;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class AutowiringConfig {

    @Bean("std1")
    public Student student1(){
        Student s = new Student();
        s.setId(1);
        s.setName("Avinash");
        return s;
    }

    @Bean("subject")
    public Subject subject(){
        Subject s = new Subject();
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        s.setSubList(list);

        return s;
    }


    @Bean("address1")
    public Address1 address1(){
        Address1 a = new Address1();
        a.setRoomNo(999);
        a.setCity("Beed");
        return a;
    }

}
