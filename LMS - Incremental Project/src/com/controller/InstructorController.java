package com.controller;

import com.dao.InstructorDao;
import com.dao.impl.InstructorDaoImpl;
import com.dto.InstructorCourseDto;

import java.util.List;

public class InstructorController {
    InstructorDao dao=new InstructorDaoImpl();
    public void displayMenu(){
        IO.println("1. Show instructor Courses");
        IO.println("2. Update/edit instructor profile");
        IO.println("0. to exit");
    }

    public List<InstructorCourseDto> getInstructorCourses(){
        return dao.getInstructorCourses();
    }
    public void updateDetails(){
        IO.println("1. Update username and password");
        IO.println("2. Update contact details");
        IO.println("3. Update address details");
    }
    public void updateUserDetails(String username,String password){
        dao.updateUserDetails(username,password);
    }
    public void updateContactDetails(String contact,String mailId){
        dao.updateContactDetails(contact,mailId);
    }
    public void updateAddressDetail(String city,String state,String zipCode){
        dao.updateAddressDetail(city,state,zipCode);
    }

}
