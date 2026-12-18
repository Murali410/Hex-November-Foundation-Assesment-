package com.repository;

import com.dto.ProductReview;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductReviewRepository {
    public List<ProductReview> getProductReview(int id){
        List<ProductReview> list=new ArrayList<>();
        try(Connection con= DBConnection.dbConnect()){
            String sql= """
                    select p.id as product_id,p.name as product_name,r.rating as rating,r.review_text as review
                    from product p
                    join review1 r
                    on p.id=r.product_id
                    where p.id=?;
                    """;
            PreparedStatement ps= con.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                ProductReview pr=new ProductReview(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getInt("rating"),
                        rs.getString("review")
                );
                list.add(pr);
            }
            return list;
        }catch(SQLException e){
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
