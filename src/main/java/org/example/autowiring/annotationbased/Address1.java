package org.example.autowiring.annotationbased;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address1 {

    private int roomNo;
    private String  city;
}
