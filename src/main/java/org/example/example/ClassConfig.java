package org.example.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClassConfig {

    @Bean
    public PostConstructAndPreDestroy postConstructAndPreDestroy(){
        return new PostConstructAndPreDestroy();
    }
}
