package com.repository;

import com.controller.AdminController;
import com.controller.AuthController;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;
import com.utility.DBConnection;

import java.sql.*;
import java.util.*;
import java.util.stream.Collectors;

public class LearnerRepository {
    Scanner sc=new Scanner(System.in);
    AdminController controller=new AdminController();
    public Map<String,List<LearnerCourseDto>> getEnrolledCourse() {
        List<LearnerCourseDto> list = new ArrayList<>();
        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select lc.id as id,l.name as name,c.name as course_name,lc.date_of_enroll as date_of_enroll,lc.amount_paid as amount_paid,lc.discount as discount
                    from learner_course lc
                     join learner l on l.id=lc.learner_id
                     join course c on c.id=lc.course_id
                    """;
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                LearnerCourseDto dto = new LearnerCourseDto(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course_name"),
                        rs.getDate("date_of_enroll"),
                        rs.getDouble("amount_paid"),
                        rs.getInt("discount")
                );
                list.add(dto);
            }
            return list.stream()
                    .collect(Collectors.groupingBy(LearnerCourseDto::learnerName));
        } catch (SQLException e) {
            return new HashMap<>();
        }
    }
    public List<CourseInstructorStatDto> getCourseInstructorStat(){
        List<CourseInstructorStatDto> list=new ArrayList<>();
        try(Connection con=DBConnection.dbConnect()){
            String sql= """
                    select i.name, count(c.id) as num_of_courses
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    group by i.name
                    """;
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                CourseInstructorStatDto dto=new CourseInstructorStatDto(
                        rs.getString("name"),
                        rs.getInt("num_of_courses")
                );
                list.add(dto);
            }
            return list;
        }catch(SQLException e){
            e.printStackTrace();
            return null;
        }finally {
            DBConnection.dbClose();
        }
    }
    public void enrollCourse(){
        try(Connection con=DBConnection.dbConnect()){
            String sql="{call enroll_course(?,?,?)}";
            CallableStatement callableStatement=con.prepareCall(sql);
            callableStatement.setInt(1,getUserId());
            IO.println("Enter the course id to enroll");
            controller.getCourseListInfo();
            int courseId=sc.nextInt();
            callableStatement.setInt(2,courseId);
            IO.println("Enter the amount paid :");
            double fees=sc.nextDouble();
            callableStatement.setDouble(3,fees);
            callableStatement.execute();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void updateUserDetails(String userName,String password){
        try(Connection con=DBConnection.dbConnect()){
            String sql="update user set username=? , password=? where id=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,userName);
            ps.setString(2,password);
            ps.setInt(3,getUserId());
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void updateUserContact(String primaryContact,String mainMailId){

        String sql= """
                update contact c
                join learner l
                on c.id=l.contact_id
                set primary_contact=?,main_mailid=?
                where l.id=?;
                """;
        try(Connection con=DBConnection.dbConnect()){
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,primaryContact);
            ps.setString(2,mainMailId);
            ps.setInt(3,getLearnerId());
            int val=ps.executeUpdate();
            if(val>0) IO.println("Updated successfully");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void updateUserAddress(String city,String state,String zipcode){
        String sql= """
                update address a
                join learner l
                on l.address_id=a.id
                set city=?,state=?,zipcode=?
                where l.id=?;
                """;
        try(Connection con=DBConnection.dbConnect()){
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,city);
            ps.setString(2,state);
            ps.setString(3,zipcode);
            ps.setInt(4,getLearnerId());
            ps.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public int getLearnerId(){
        String sql= """
                select l.id as id
                from learner l join user u
                on l.user_id=u.id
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
    public int getUserId(){
        try(Connection con=DBConnection.dbConnect()){
            String sql="select id from user where username=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,AuthController.user);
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
}
