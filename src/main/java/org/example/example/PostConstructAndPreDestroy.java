package org.example.example;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class PostConstructAndPreDestroy {


    @PostConstruct
    public void startABC() {
        System.out.println("ClassABC Started");
    }

    @PreDestroy
    public void closeABC(){
        System.out.println("ClassABC Closed");
    }

    @Override
    public String toString() {
        return "Hi Form ABC Class";
    }
}
