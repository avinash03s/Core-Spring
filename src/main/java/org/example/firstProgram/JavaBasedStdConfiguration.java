package org.example.firstProgram;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaBasedStdConfiguration {

    @Bean(name = "s1")
    public Student student(){
        Student s1 = new Student(100,"Avi","Beed");
        return s1;
    }
}
