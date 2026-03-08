package org.example.autowiring.annotationbased;

import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    private int id;
    private String name;

    @Autowired
    private Address1 address1;

    @Autowired
    private Subject subject;

}
