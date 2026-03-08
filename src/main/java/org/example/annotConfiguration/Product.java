package org.example.annotConfiguration;

import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor

@Component
public class Product {

    @Value("101")
    private int id;

    @Value("BOAT")
    private String brandName;

    @Value("2007")
    private String launchYear;

}
