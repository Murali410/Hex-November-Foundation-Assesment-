package com.dao;

import com.enums.SortDirections;
import com.model.Student;

import java.util.List;

public interface MySampleDao {
    int sumI(int a,int b);
    String computeGrade(List<Double> list);
    List<String> getCityFromStudentsList(List<Student> list);
    long coutStudentsByCity(List<Student> list,String city);
    List<Student> sortStudentByAge(List<Student> list, SortDirections direction);
}
