package com.repository;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.model.Instructor;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {
    public List<CourseDto> getCourseInfo(){
        List<CourseDto> list=new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()){
           String sql= """
                   select c.id as course_id,
                   c.name as course_name,
                   c.fee,
                   i.name as instructor_name,
                   d.name as department_name
                   from course c
                   JOIN instructor i ON c.instructor_id = i.id
                   JOIN department d ON c.department_id = d.id
                    """;
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                CourseDto courseDto = new CourseDto(
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getDouble("fee"),
                        rs.getString("instructor_name"),
                        rs.getString("Department_name")
                );
                list.add(courseDto);
            }
            return list;
        }catch(SQLException e){
            IO.println(e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    public void instructorSignup(Instructor instructor) throws SQLException {
        Connection con=DBConnection.dbConnect();
        try{
            con.setAutoCommit(false);
            String sql = "insert into user(username,password,is_active,role) values (?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1,instructor.getUser().getUserName());
            ps.setString(2,instructor.getUser().getPassword());
            ps.setBoolean(3,instructor.getUser().isActive());
            ps.setString(4,instructor.getUser().getRole().toString());
            ps.executeUpdate();
            ResultSet rs=ps.getGeneratedKeys();
            rs.next();
            long userId=rs.getInt(1);
            sql = "insert into contact(primary_contact,main_mailid) values(?,?)";
            ps=con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1,instructor.getContact().getPrimaryContact());
            ps.setString(2,instructor.getContact().getPrimaryEmail());
            ps.executeUpdate();
            rs=ps.getGeneratedKeys();
            rs.next();
            long contactId=rs.getInt(1);

            sql="insert into instructor(name,salary,user_id,contact_id) values (?,?,?,?)";
            ps=con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1,instructor.getName());
            ps.setDouble(2,instructor.getSalary());
            ps.setLong(3,userId);
            ps.setLong(4,contactId);
            ps.executeUpdate();
            con.commit();
        } catch (SQLException e) {
            con.rollback();
            IO.println(e.getMessage());
            e.printStackTrace();
        }finally{
            if(con!=null) DBConnection.dbClose();
        }
    }
    public List<LearnerDto> getLearnerInfo(){
        List<LearnerDto> list=new ArrayList<>();
        try(Connection con=DBConnection.dbConnect()){
            String sql = """
                       select l.id as id,
                       l.name as name,
                       u.username as username,
                       c.main_mailid as email,
                       coalesce(a.city , 'Not Provided') as city
                       from learner l
                       LEFT JOIN user u ON l.user_id = u.id
                       LEFT JOIN contact c ON l.contact_id = c.id
                       LEFT JOIN address a ON l.address_id = a.id
                    """;
            PreparedStatement ps=con.prepareStatement(sql);
           ResultSet rs = ps.executeQuery();
           while(rs.next()){
               list.add(new LearnerDto(rs.getInt("id"),rs.getString("name"),rs.getString("username"),rs.getString("email"),rs.getString("city")));
           }
           return list;
        }catch(SQLException e){
            e.printStackTrace();
            IO.println(e.getMessage());
            return new ArrayList<>();
        }
    }
    public List<InstructorDto> getInstructorInfo(){
        List<InstructorDto> list=new ArrayList<>();
        try(Connection con=DBConnection.dbConnect()){
            String sql = """
                    select i.id as id,
                    i.name as name,
                    i.salary as salary,
                    u.username as username,
                    c.main_mailid as email,
                    coalesce(a.city , 'Not Provided') as city
                    from instructor i
                    left join user u on u.id=i.user_id
                    left join contact c on c.id=i.contact_id
                    left join address a on a.id=i.address_id;
                    """;
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                InstructorDto instructorDto = new InstructorDto(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary"),
                        rs.getString("username"),
                        rs.getString("email"),
                        rs.getString("city")
                );
                list.add(instructorDto);

            }
            return list;
        }catch(SQLException e){
            IO.println(e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }

    }

    public void deleteUser(int id){
        String sql="delete from user where id=?";
        try(Connection con=DBConnection.dbConnect()){
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,id);
            int val= ps.executeUpdate();
            if(val>0) IO.println("user with id: "+id+"deleted successfully");
            else IO.println("user with id"+id+"does not exists");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

}
