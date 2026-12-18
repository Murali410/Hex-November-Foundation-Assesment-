package com.repository;

import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Learner;
import com.utility.DBConnection;

import java.sql.*;

public class AuthRepository {
    public Role login(String userName, String password){
        try(Connection con= DBConnection.dbConnect()){
            String sql="{call login(?,?,?)}";
            CallableStatement callableStatement = con.prepareCall(sql);
            callableStatement.setString(1,userName);
            callableStatement.setString(2,password);
            callableStatement.registerOutParameter(3, Types.VARCHAR);
            callableStatement.execute();
            String role=callableStatement.getString(3);
            return Role.valueOf(role.toUpperCase());
        } catch (SQLException e) {
            e.printStackTrace();
            throw new InvalidCredentialsException("Invalid credentials");
        }
    }
    public void signUp(Learner learner) throws SQLException {
        Connection con=DBConnection.dbConnect();
        try{
            // Step 0. set autocommit=0
            con.setAutoCommit(false);
            // Step 1. insert user and read its id given by DB
            String sql = "insert into user(username,password,is_active,role) values(?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1,learner.getUser().getUserName());
            ps.setString(2,learner.getUser().getPassword());
            ps.setBoolean(3,learner.getUser().isActive());
            ps.setString(4,learner.getUser().getRole().toString());
            ps.executeUpdate();
            ResultSet rs=ps.getGeneratedKeys();
            rs.next();
            long userId=rs.getInt(1);

            sql="insert into contact(primary_contact,main_mailid) values(?,?)";
            ps=con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1,learner.getContact().getPrimaryContact());
            ps.setString(2,learner.getContact().getPrimaryEmail());
            ps.executeUpdate();
            rs= ps.getGeneratedKeys();
            rs.next();
            long contactId=rs.getInt(1);

            sql="insert into learner(name,user_id,contact_id) values(?,?,?)";
            ps=con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1,learner.getName());
            ps.setLong(2,userId);
            ps.setLong(3,contactId);
            ps.executeUpdate();
            con.commit();
        }catch(SQLException e){
            con.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }
}
