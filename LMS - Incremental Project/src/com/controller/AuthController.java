package com.controller;

import com.dao.AdminDao;
import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.dto.*;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Contact;
import com.model.Instructor;
import com.model.Learner;
import com.model.User;

import java.util.List;
import java.util.Scanner;

public class AuthController {
    Scanner sc = new Scanner(System.in);
    AuthDao dao=new AuthDaoImpl();
    AdminController adminController=new AdminController();
    LearnerController learnerController=new LearnerController();
    InstructorController instructorController=new InstructorController();
    public static String user="";
    public void displayMenu(){
        IO.println("----------Login---------");
        IO.println("1.Login");
        IO.println("2.Register");
        IO.println("3. to view product review");
        IO.println("0.Exit");
        IO.println("-------------------");
    }
    public void login(){
        sc.nextLine();
        IO.println("Enter username :");
        String username = sc.nextLine();
        user=username;
        IO.println("Enter Password : ");
        String password = sc.nextLine();
        try{
            Role role=dao.login(username,password);
            IO.println("Welcome "+username);
            IO.println("Menu of "+role+" will be displayed here");
            switch(role){
                case Role.LEARNER -> {
                    learnerController.process();
                }
                case Role.INSTRUCTOR -> {
                    int input=0;
                    while(true){
                        instructorController.displayMenu();

                        IO.println("Enter your choice :");
                        input=sc.nextInt();
                        if(input==0) break;
                        switch(input){
                            case 1->{
                                List<InstructorCourseDto> list=instructorController.getInstructorCourses();
                                list.forEach(System.out::println);
                            }
                            case 2->{
                                instructorController.updateDetails();
                                IO.println("Enter your choice: ");
                                input=sc.nextInt();
                                sc.nextLine();
                                switch (input){
                                    case 1->{
                                        IO.println("Enter the username to update:");
                                        String userName=sc.nextLine();
                                        IO.println("Enter password to update:");
                                        String pass=sc.nextLine();
                                            instructorController.updateUserDetails(username,pass);
                                    }
                                    case 2->{
                                        IO.println("Enter the contact detail to update");
                                        String contact= sc.nextLine();
                                        IO.println("Enter mail id to update");
                                        String mailId=sc.nextLine();
                                        instructorController.updateContactDetails(contact,mailId);
                                    }
                                    case 3->{
                                        IO.println("Enter the city to update:");
                                        String city=sc.nextLine();
                                        IO.println("Enter state to update");
                                        String state=sc.nextLine();
                                        IO.println("Enter zipcode to update");
                                        String zipCode=sc.nextLine();
                                        instructorController.updateAddressDetail(city,state,zipCode);
                                    }
                                }
                            }
                        }

                    }
                }
                case Role.ADMIN -> {
                    adminController.displayMenu();
                    int input=sc.nextInt();
                    if(input ==0) break;
                    switch(input){
                        case 1 ->{
                            adminController.instructorSignUp();
                        }
                        case 2->{
                           adminController.getCourseListInfo();

                        }
                        case 3->{
                            List<LearnerDto> list=adminController.getLearnerInfo();
                            list.forEach(System.out::println);
                        }
                        case 4->{
                            List<InstructorDto> list=adminController.getInstructorInfo();
                            list.forEach(System.out::println);
                        }
                        case 5->{
                            List<CourseDto> list=adminController.getCourseInfoByDepartment();
                            list.forEach(System.out::println);
                        }
                        case 6->{
                            List<CourseDto> list=adminController.getCourseInfoWithSorting();
                            list.forEach(System.out::println);
                        }
                        case 7->{
                            IO.println("Enter user id to delete");
                            int userId=sc.nextInt();
                            adminController.deleteUser(userId);
                        }
                        default ->{
                            IO.println("Invalid course info, try again");
                        }
                    }
                }
            }
        }catch(InvalidCredentialsException e){
            IO.println(e.getMessage());
        }
    }
    public void signUp(){
        IO.println("Enter name :");
        String name=sc.nextLine();
        IO.println("Enter username :");
        String username=sc.nextLine();
        IO.println("Enter password :");
        String password=sc.nextLine();
        IO.println("Enter primary contact :");
        String phone=sc.nextLine();
        IO.println("Enter primary mailid :");
        String mail=sc.nextLine();

        User user=new User(username,password,Role.LEARNER,true);
        Contact contact=new Contact(mail,phone);
        Learner learner=new Learner(name,user,contact);
        dao.signUp(learner);
    }

    public void getProductReviewDetails(){
        ProductController controller=new ProductController();
        IO.println("Enter the product id to get review");
        int id=sc.nextInt();
        List<ProductReview> list=controller.getProductReview(id);
        list.forEach(System.out::println);
    }

}
