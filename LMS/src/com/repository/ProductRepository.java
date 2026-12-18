package com.repository;

import com.dto.CategoryDto;
import com.dto.EnrolledCourseDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    List<CategoryDto> list = new ArrayList<>();
    String sql = """
               select c.name as "category_name", count(p.id) as "number_of_products"
               from category c
               join product p on p.category_id = c.id
               group by c.name , c.id
               """;
public List<CategoryDto> noOfItemsPerCat(){
    try(Connection con = DBConnection.dbConnect()){

        PreparedStatement ps  = con.prepareStatement(sql);
        try (ResultSet rst = ps.executeQuery()) {
            while (rst.next()) {

                CategoryDto dto = new CategoryDto(
                        rst.getString("category_name"),
                        rst.getInt("number_of_products")

                );

                list.add(dto);
            }
        }

    }
    catch (SQLException e){
        e.printStackTrace();
    }
    return list;
}
}
