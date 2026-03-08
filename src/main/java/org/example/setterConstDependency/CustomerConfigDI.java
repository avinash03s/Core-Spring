package org.example.setterConstDependency;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerConfigDI {

    /// setter DI
    @Bean("customer")
    public Customer customer1(){
        Customer ob1 = new Customer();
        ob1.setId(264);
        ob1.setName("Avinash Surwase");
        ob1.setAddress(address1()); /// setter DI
        return ob1;
    }

    @Bean("address")
    public Address address1(){
        Address ad1 = new Address();
        ad1.setHouseNo(45);
        ad1.setCity("Beed");
        ad1.setPinCode("431122");
        return ad1;
    }

    /// constructor DI
    @Bean("cus")
    public Customer customer2(){
        Customer ob1 = new Customer(1,"Rahul",address2());///constructor DI
        return ob1;
    }

    @Bean("add")
    public Address address2(){
        Address ad = new Address(20,"Beed","55555");
        return ad;
    }

}
