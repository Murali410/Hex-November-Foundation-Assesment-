package com.dao.impl;

import com.dao.InstructorDao;
import com.dto.InstructorCourseDto;
import com.dto.InstructorDto;
import com.repository.InstructorRepository;

import java.util.List;

public class InstructorDaoImpl implements InstructorDao {
    InstructorRepository instructorRepository=new InstructorRepository();
    @Override
    public List<InstructorCourseDto> getInstructorCourses() {
        return instructorRepository.getInstructorCourses();
    }

    @Override
    public void updateUserDetails(String username, String password) {
        instructorRepository.updateUserDetails(username,password);
    }

    @Override
    public void updateContactDetails(String contact, String mailId) {
        instructorRepository.updateContactDetails(contact,mailId);
    }

    @Override
    public void updateAddressDetail(String city, String state, String zipCode) {
        instructorRepository.updateAddressDetail(city,state,zipCode);
    }
}
