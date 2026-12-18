package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class LearnerDaoImpl implements LearnerDao {
    LearnerRepository learnerRepository=new LearnerRepository();
    AdminRepository adminRepository=new AdminRepository();

    List<CourseDto> list=adminRepository.getCourseInfo();
    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        return list.stream()
                .collect(Collectors.groupingBy(CourseDto :: instructorName));

    }

    @Override
    public Map<String, List<LearnerCourseDto>> getEnrolledCourse(String user) {
        return learnerRepository.getEnrolledCourse();
    }

    @Override
    public List<CourseInstructorStatDto> getCourseInstructorStat() {
       return  learnerRepository.getCourseInstructorStat();
    }

    @Override
    public void enrollCourse() {
        learnerRepository.enrollCourse();
    }

    @Override
    public void updateUserDetails(String userName, String password) {
        learnerRepository.updateUserDetails(userName,password);
    }

    @Override
    public void updateUserContact(String contact, String mailid) {
        learnerRepository.updateUserContact(contact,mailid);
    }

    @Override
    public void updateUserAddress(String city, String state, String zipcode) {
        learnerRepository.updateUserAddress(city,state,zipcode);
    }


}
