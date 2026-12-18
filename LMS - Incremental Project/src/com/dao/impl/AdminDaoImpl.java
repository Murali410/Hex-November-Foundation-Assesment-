package com.dao.impl;

import com.dao.AdminDao;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.model.Instructor;
import com.repository.AdminRepository;
import com.utility.CourseUtility;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class AdminDaoImpl implements AdminDao {
    Scanner sc=new Scanner(System.in);
    AdminRepository adminRepository = new AdminRepository();

    @Override
    public void instructorSignUp(Instructor instructor) {
        try{
            adminRepository.instructorSignup(instructor);
        }catch(SQLException e){
           IO.println( e.getMessage());
        }

    }

    @Override
    public List<CourseDto> getCourseInfo() {
        return adminRepository.getCourseInfo();
    }

    @Override
    public List<LearnerDto> getLearnerInfo() {
        return adminRepository.getLearnerInfo();
    }

    @Override
    public List<InstructorDto> getInstructorInfo() {
        return adminRepository.getInstructorInfo();
    }

    @Override
    public List<CourseDto> getCourseInfoByDepartment() {
        List<CourseDto> list = adminRepository.getCourseInfo();
        List<String> listDept = list.stream()
                .map(c -> c.departmentName())
                .distinct()
                .toList();
        int count =1;
        for(String dept : listDept){
            IO.println("Press "+count++ +" for "+dept);
        }
        int input=sc.nextInt();
        if(input<1 || input>listDept.size()){
            IO.println("Invalid input");
            return new ArrayList<>();
        }
        List<CourseDto> filteredList = list.stream()
                .filter(dto->dto.departmentName().equals(listDept.get(input-1)))
                .toList();
        return filteredList;
    }

    @Override
    public List<CourseDto> getCourseInfoWithSorting() {
       List<CourseDto> list = adminRepository.getCourseInfo();
       IO.println("1. to sort fee by ASC");
       IO.println("2. to sort fee by DESC");
       IO.println("3. to sort id by natural sorting");
       IO.println("4. to sort by course name");
       int input = sc.nextInt();
       switch(input){
           case 1->{
               return list.stream()
                       .sorted(new CourseUtility())
                       //.sorted((CourseDto o1, CourseDto o2) -> (int)(o1.fee()-o2.fee()))
                       .toList();
           }
           case 2->{
               return list.stream()
                       .sorted((CourseDto o1, CourseDto o2)->{
                           return (int)(o2.fee()-o1.fee());
                       })
                       .toList();
           }
           case 3->{
               return list.stream()
                       .sorted(Comparator.comparing(CourseDto :: courseId))
                       .toList();
           }
           case 4->{
               return list.stream()
                       .sorted((CourseDto c1 ,CourseDto c2) -> c1.courseName().compareToIgnoreCase(c2.courseName()))
                       .toList();
           }
           default ->{
               IO.println("Invalid input");
               return new ArrayList<>();
           }
       }
    }

    @Override
    public void deleteUser(int id) {
        adminRepository.deleteUser(id);
    }
}
