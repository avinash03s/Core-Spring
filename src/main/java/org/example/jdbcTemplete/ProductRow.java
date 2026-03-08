package org.example.jdbcTemplete;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;


public class ProductRow implements RowMapper<Product> {

    @Override
    public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
        Product p = new Product();
        p.setBrandId(rs.getInt("id"));
        p.setBrandName(rs.getString("name"));
        return p;
    }
}
