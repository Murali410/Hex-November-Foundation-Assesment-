package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;

import java.util.List;
import java.util.Map;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();
    Map<String,List<LearnerCourseDto>> getEnrolledCourse(String user);
    List<CourseInstructorStatDto> getCourseInstructorStat();
    void enrollCourse();
    void updateUserDetails(String userName,String password);
    void updateUserContact(String primaryContact,String mailid);
    void updateUserAddress(String city,String state , String zipcode);
}
