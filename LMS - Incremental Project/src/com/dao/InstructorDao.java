package com.dao;

import com.dto.InstructorCourseDto;

import java.util.List;

public interface InstructorDao {
    public List<InstructorCourseDto> getInstructorCourses();
    public void updateUserDetails(String username,String password);
    public void updateContactDetails(String contact,String mailId);
    public void updateAddressDetail(String city,String state,String zipCode);
}
