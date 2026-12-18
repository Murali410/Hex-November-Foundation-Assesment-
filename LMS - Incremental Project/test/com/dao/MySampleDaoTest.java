package com.dao;

import com.dao.impl.MysampleDaoImpl;
import com.enums.SortDirections;
import com.exception.InvalidInputException;
import com.exception.InvalidListException;
import com.model.Student;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class MySampleDaoTest {
    MySampleDao dao=new MysampleDaoImpl();

    // test methods are always void
    @Test
    public void sum(){
        // use case 1 : both positive
        Assertions.assertEquals(8,dao.sumI(4,4));

        // UC 2: +ve + -ve
        Assertions.assertEquals(-3,dao.sumI(6,-9));

        // UC 3: -ve + -ve
        Assertions.assertEquals(-4,dao.sumI(-8,4));
    }

    @Test
    public void computeGrade(){
        Assertions.assertEquals("List should not be null or empty",Assertions.assertThrows(InvalidListException.class,()->dao.computeGrade(List.of())).getMessage());
        Assertions.assertEquals("List should not be null or empty",Assertions.assertThrows(InvalidListException.class,()->dao.computeGrade(null)).getMessage());

        List<Double> list1 = List.of(75d,86d);
        List<Double> list2 = List.of(75d,86d,54D,65D,34D,90D,54D,67D,54D);
        Assertions.assertEquals("List should have min 3 subjects and max of 7 subjects",Assertions.assertThrows(InvalidInputException.class,()->dao.computeGrade(list1)).getMessage());
        Assertions.assertEquals("List should have min 3 subjects and max of 7 subjects",Assertions.assertThrows(InvalidInputException.class,()->dao.computeGrade(list2)).getMessage());

        List<Double> list3 = List.of(75d,86d, -45d);
        List<Double> list4 = List.of(75d,86d,54D,65D, 101d);
        Assertions.assertEquals("Marks should not be less than 0 or greated than 100",Assertions.assertThrows(InvalidInputException.class,()->dao.computeGrade(list3)).getMessage());
        Assertions.assertEquals("Marks should not be less than 0 or greated than 100",Assertions.assertThrows(InvalidInputException.class,()->dao.computeGrade(list4)).getMessage());

        // UC 4: Correct input, 4 subjects given, check for grade (A)
        List<Double> list5 = List.of(75d,86d,84D,65D );
        Assertions.assertEquals("A",dao.computeGrade(list5));

        // UC 5: Correct input, 4 subjects given, check for grade (B)
        List<Double> list6 = List.of(75d,86d,54D,65D );
        Assertions.assertEquals("B",dao.computeGrade(list6));

        // UC 6: Correct input, 4 subjects given, check for grade (C)
        List<Double> list7 = List.of(55d,56d,54D,65D );
        Assertions.assertEquals("C",dao.computeGrade(list7));
    }

    List<Student> list;
    Student s1;
    Student s2;
    Student s3;
    Student s4;
    Student s5;

    @BeforeEach   // before each test case
    public void init(){
        s1 = new Student(1,"Student-1",20,"chennai");
        s2 = new Student(2,"Student-2",19,"mumbai");
        s3 = new Student(3,"Student-3",18,"salem");
        s4 = new Student(4,"Student-4",17,"chennai");
        s5 = new Student(5,"Student-5",16,"chennai");
        list= Arrays.asList(s1,s2,s3,s4,s5);
    }

    @Test
    public void getCityFromStudentsList(){
        Assertions.assertEquals("List cannot be null or empty",Assertions.assertThrows(InvalidListException.class,()->dao.getCityFromStudentsList(List.of())).getMessage());
        List<String> city = Arrays.asList("chennai","mumbai","salem");
        Assertions.assertEquals(city,dao.getCityFromStudentsList(list));
    }
    @Test
    public void coutStudentsByCity(){
        Assertions.assertEquals("List cannot be null or empty",Assertions.assertThrows(InvalidListException.class,()->dao.getCityFromStudentsList(List.of())).getMessage());
        Assertions.assertEquals(3,dao.coutStudentsByCity(list,"chennai"));
    }
    @Test
    public void sortStudentByAge(){
        Assertions.assertEquals("direction cannot be null",Assertions.assertThrows(InvalidInputException.class,()->dao.sortStudentByAge(list,null)).getMessage());
        Assertions.assertEquals("List cannot be null or empty",Assertions.assertThrows(InvalidListException.class,()->dao.getCityFromStudentsList(List.of())).getMessage());
        List<Student> expectedList=Arrays.asList(s1,s2,s3,s4,s5);
        //ASC
        Assertions.assertEquals(expectedList.reversed(),dao.sortStudentByAge(list, SortDirections.ASC));
        //DESC
        Assertions.assertEquals(expectedList,dao.sortStudentByAge(list,SortDirections.DESC));
    }
    @AfterEach
    public void destroy(){
        s1=null;
        s2=null;
        s3=null;
        s4=null;
        s5=null;
        list=null;
    }

}
