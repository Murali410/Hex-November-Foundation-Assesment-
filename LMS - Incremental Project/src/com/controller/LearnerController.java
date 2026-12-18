package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {
    Scanner sc=new Scanner(System.in);
    LearnerDao dao=new LearnerDaoImpl();
    public void process(){
        while(true){
            IO.println("-------------Learner dashboard------------");
            IO.println("1. to see all enrolled courses");
            IO.println("2. to enroll in a course");
            IO.println("3. view courses by instructor");
            IO.println("4. 4. View Courses & Instructor Stat");
            IO.println("5. Update learner details");
            IO.println("0. Exit");
            IO.println("---------------------------");
            int input=sc.nextInt();
            if(input ==0 ) break;
            switch(input){
                case 1->{
                    AuthController authController=new AuthController();
                    Map<String,List<LearnerCourseDto>> map = dao.getEnrolledCourse(authController.user);
                    IO.println(map.get(authController.user));
                }
                case 2 ->{
                    dao.enrollCourse();
                }
                case 3-> {
                    Map<String, List<CourseDto>> map = dao.viewCoursesByInstructorV1();
                    for (String key : map.keySet()) {
                        IO.println("Instructor: " + key.toUpperCase());
                        IO.println("--courses taught by instructor " + key);
                        map.get(key).forEach(System.out::println);
                    }
                }
                    case 4 -> {
                        List<CourseInstructorStatDto> list = dao.getCourseInstructorStat();
                        list.forEach(System.out::println);
                    }
                    case 5->{
                        updateLearner();
                        int ch= sc.nextInt();
                        sc.nextLine();
                        switch(ch){
                            case 1->{
                                IO.println("Enter your username to update");
                                String username= sc.nextLine();
                                IO.println("Enter password to update:");
                                String password=sc.nextLine();
                                dao.updateUserDetails(username,password);
                            }
                            case 2->{
                                IO.println("Enter city name to update:");
                                String city= sc.nextLine();
                                IO.println("Enter state to update");
                                String state=sc.nextLine();
                                IO.println("Enter zipcode to update");
                                String zipcode= sc.nextLine();
                                dao.updateUserAddress(city,state,zipcode);
                            }
                            case 3->{
                                IO.println("Enter primary contact to update");
                                String contact=sc.nextLine();
                                IO.println("Enter mainmailid to update");
                                String mailId= sc.nextLine();
                                dao.updateUserContact(contact,mailId);
                            }
                        }
                    }
                }
            }
        }
        public static void updateLearner(){
        IO.println("1. Update username and password");
        IO.println("2. Update address detail");
        IO.println("3. Update contact detail");
        IO.println("Enter your choice:");
        }
    }

