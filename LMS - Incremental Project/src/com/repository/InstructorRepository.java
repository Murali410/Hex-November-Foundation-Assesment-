package com.repository;

import com.controller.AuthController;
import com.dto.InstructorCourseDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InstructorRepository {
    public int getUserId(){
        try(Connection con= DBConnection.dbConnect()){
            String sql="select id from user where username=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1, AuthController.user);
            ResultSet rs=ps.executeQuery();
            rs.next();
            IO.println(rs.getInt("id"));
            return rs.getInt("id");
        }
        catch(SQLException e){
            e.printStackTrace();
            return 0;
        }
    }

    public int getInstructorId(){
        String sql= """
                select i.id as id
                from instructor i join user u
                on i.user_id=u.id
                where u.id=?
                """;
        try(Connection con=DBConnection.dbConnect()){
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,getUserId());
            ResultSet rs=ps.executeQuery();
            rs.next();
            return rs.getInt("id");
        }catch(SQLException e){
            e.printStackTrace();
            return 0;
        }
    }

    public List<InstructorCourseDto> getInstructorCourses(){
        List<InstructorCourseDto> list=new ArrayList<>();
        String sql= """
                select c.name as course_name,i.name as instructor_name,d.name as department_name
                from course c
                join instructor i
                on c.instructor_id=i.id
                join department d
                on d.id=c.department_id
                where i.id=?
                """;
        try(Connection con=DBConnection.dbConnect()){
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,getInstructorId());
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                InstructorCourseDto dto=new InstructorCourseDto(
                        rs.getString("course_name"),
                        rs.getString("instructor_name"),
                        rs.getString("department_name")
                );
                list.add(dto);
            }
            return list;
        }catch(SQLException e){
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    public void updateUserDetails(String username,String password){
        String sql="update user set username=?,password=? where id=?";
        try(Connection con=DBConnection.dbConnect()){
           PreparedStatement ps= con.prepareStatement(sql);
           ps.setString(1,username);
           ps.setString(2,password);
           ps.setInt(3,getUserId());
           int val=ps.executeUpdate();
           if(val>0) IO.println("user details updated successfully");
           else IO.println("failed to update the user details");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public void updateContactDetails(String contact,String mailId){
        String sql= """
                update contact c
                join instructor i
                on c.id=i.contact_id
                set primary_contact=?,main_mailid=?
                where i.id=?
                """;
        try(Connection con=DBConnection.dbConnect()){
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,contact);
            ps.setString(2,mailId);
            ps.setInt(3,getInstructorId());
            int val=ps.executeUpdate();
            if(val>0) IO.println("Contact details updated successfully");
            else IO.println("Failed to update contact details");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void updateAddressDetail(String city,String state,String zipCode){
        String sql= """
                update address a
                join instructor i
                on a.id=i.address_id
                set city=?,state=?,zipcode=?
                where i.id=?;
                """;
        try(Connection con=DBConnection.dbConnect()){
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,city);
            ps.setString(2,state);
            ps.setString(3,zipCode);
            ps.setInt(4,getInstructorId());
            int val=ps.executeUpdate();
            if(val>0) IO.println("Address details updated successfully");
            else IO.println("Failed to update address detail");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
