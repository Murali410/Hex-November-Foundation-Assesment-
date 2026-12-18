package com.controller;

import com.dao.AdminDao;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.enums.Role;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;

import java.util.List;
import java.util.Scanner;

public class AdminController {
    AdminDao dao=new AdminDaoImpl();

    Scanner sc=new Scanner(System.in);
    public void displayMenu(){
        IO.println("1. to onboard instructor");
        IO.println("2. to view course info");
        IO.println("3. to view learner info");
        IO.println("4. to view instructor info");
        IO.println("5. get Course Info By Department");
        IO.println("6 to view course info with sorting options");
        IO.println("7. to delete the user");
        IO.println("0. to exit");
        IO.println("-----------------------");
    }

    public void instructorSignUp(){

            IO.println("Enter name :");
            String name=sc.nextLine();
            IO.println("Enter salary : ");
            double salary=sc.nextDouble();
            sc.nextLine();
            IO.println("Enter username :");
            String username=sc.nextLine();
            IO.println("Enter password :");
            String password=sc.nextLine();
            IO.println("Enter primary contact :");
            String phone=sc.nextLine();
            IO.println("Enter primary mailid :");
            String mail=sc.nextLine();

            User user=new User(username,password, Role.INSTRUCTOR,true);
            Contact contact=new Contact(phone,mail);
            Instructor instructor=new Instructor(name,salary,user,contact);
            dao.instructorSignUp(instructor);

    }
    public void getCourseListInfo(){
        List<CourseDto> list = dao.getCourseInfo();
        list.forEach(System.out::println);
    }
    public List<LearnerDto> getLearnerInfo(){
        return dao.getLearnerInfo();
    }
    public List<InstructorDto> getInstructorInfo(){
        return dao.getInstructorInfo();
    }
    public List<CourseDto> getCourseInfoByDepartment(){
        return dao.getCourseInfoByDepartment();
    }
    public List<CourseDto> getCourseInfoWithSorting(){
        return dao.getCourseInfoWithSorting();
    }
    public void deleteUser(int id){
        dao.deleteUser(id);
    }
}
