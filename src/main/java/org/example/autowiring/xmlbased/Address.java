package org.example.autowiring.xmlbased;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Address {

    private String city;
    private Long pinCode;

    public Address(String city, Long pinCode) {
        this.city = city;
        this.pinCode = pinCode;
    }
}
