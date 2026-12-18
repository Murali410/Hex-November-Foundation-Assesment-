package com.dao.impl;

import com.dao.MySampleDao;
import com.enums.SortDirections;
import com.exception.InvalidInputException;
import com.exception.InvalidListException;
import com.model.Student;

import java.util.List;

public class MysampleDaoImpl implements MySampleDao {
    @Override
    public int sumI(int a, int b) {
        return a+b;
    }

    /*
     * Validations:
     * mark of each subject shd be between 0-100
     * there shd be min 3 subject marks and max 7 subjects
     *
     * if percent > 75 : A
     * if percent > 65 : B
     * otherwise: C
     * */
    @Override
    public String computeGrade(List<Double> list) {
        if(list==null || list.isEmpty()){
            throw new InvalidListException("List should not be null or empty");
        }
        if(list.size()<3 || list.size()>7){
            throw new InvalidInputException("List should have min 3 subjects and max of 7 subjects");
        }
        list.forEach(e->{
            if(e<0 || e>100) throw new InvalidInputException("Marks should not be less than 0 or greated than 100");
        });

        /* functional logic */
        // compute no. of subjects
        double totalMarks=list.size() * 100;
        double marksScored=list.stream().mapToDouble(e->e).sum();
        double percent = (marksScored)/totalMarks * 100;
        return percent >=75 ?"A" : percent >=65 ? "B" : "C";

    }

    @Override
    public List<String> getCityFromStudentsList(List<Student> list) {
        if(list == null || list.isEmpty()){
            throw new InvalidListException("List cannot be null or empty");
        }
        return list.stream()
                .map(Student::getCity)
                .distinct()
                .toList();
    }

    @Override
    public long coutStudentsByCity(List<Student> list, String city) {
        if(list==null || list.isEmpty()){
            throw new InvalidListException("List cannot be null or empty");
        }
        return list.stream()
                .filter(e->e.getCity().equals(city))
                .count();
    }

    @Override
    public List<Student> sortStudentByAge(List<Student> list, SortDirections direction) {
        if(list==null || list.isEmpty()){
            throw new InvalidListException("List cannot be null or empty");
        }
        if(direction == null){
            throw new InvalidInputException("direction cannot be null");
        }
        if(direction.equals(SortDirections.ASC)){
            return list.stream()
                    .sorted((Student s1,Student s2)->s1.getAge()-s2.getAge())
                    .toList();
        }else{
            return list.stream()
                    .sorted((Student s1,Student s2)->s2.getAge()-s1.getAge())
                    .toList();
        }
    }
}
