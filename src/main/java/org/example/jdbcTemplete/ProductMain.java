package org.example.jdbcTemplete;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductMain {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        /// jdbcTemplate
//        JdbcTemplate jdbc = context.getBean(JdbcTemplate.class);

        /// insert
//        int id = 103;
//        String name = "Java";
//        String insert = "INSERT INTO product_info VALUES (?,?)";
//        int count = jdbc.update(insert, id, name);
//        if (count > 0){
//            System.out.println("Done");
//        }else {
//            System.out.println("Failed");
//        }

        /// update
//        String name = "BOAT";
//        String id = "101";
//        String update = "UPDATE product_info SET name = ? WHERE id = ?";
//
//        int update1 = jdbc.update(update, name, id);
//        if (update1 > 0){
//            System.out.println("done");
//        }else {
//            System.out.println("Error");
//        }

        /// delete
//        String id = "101";
//        String delete= "DELETE FROM product_info WHERE id = ?";
//        int del = jdbc.update(delete, id);
//        if (del > 0){
//            System.out.println("done");
//        }else {
//            System.out.println("error");
//        }


        /// selection operation

//        String sql = "SELECT * FROM product_info";
//
//        List<Product> products = jdbc.query(sql, (new ProductRow()));
//        products.forEach(System.out::println);



        /// selection operation

//        String  id = "101";
//        String sql2 = "SELECT * FROM product_info WHERE id = ?";
//        List<Product> products2 = jdbc.query(sql2, (new ProductRow()),id);
//        products2.forEach(System.out::println);

        ///-------------------------------------------------------------------------------------------------------
        /// namedJdbcTemplate
        NamedParameterJdbcTemplate nTem = context.getBean(NamedParameterJdbcTemplate.class);
        Map<String ,Object> map = new HashMap<>();
        map.put("id",500);
        map.put("name","IPhone");

        String insert = "INSERT INTO product_info VALUES (:id, :name)";
        int update = nTem.update(insert, map);
        if (update > 0){
            System.out.println("done");
        }else {
            System.out.println("error");
        }


    }
}
