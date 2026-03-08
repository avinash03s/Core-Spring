package org.example.autowiring.ambuigty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

@Data
public class Employee {

    private int id;
    private String name;

    @Autowired
   @Qualifier("company1")
    private Company company;
}
