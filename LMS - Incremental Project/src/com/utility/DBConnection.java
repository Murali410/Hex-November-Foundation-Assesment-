package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static Connection con;
    public static Connection dbConnect(){
        // step - 1 load the driver
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            //IO.println("Driver loaded successfully...");
        }
        catch(ClassNotFoundException e){
            //IO.println("Failed to load driver. "+e.getMessage());
        }

        // step - 2 establish the connection

        try{
            con= DriverManager.getConnection("jdbc:mysql://localhost:3306/lms_hex","root","root");
            //IO.println("Connection established successfully...");
        }
        catch(SQLException e){
            //IO.println("Failed to establish the connection "+e.getMessage());
        }
    return con;
    }

    public static void dbClose(){
        try{
            if(!con.isClosed()){
                con.close();
            }
            //IO.println("Successfully closed the connection ...");
        }catch(SQLException e){
           // IO.println("Failed to close the connection "+e.getMessage());
        }

    }

    public
    void main(){

    }

}
