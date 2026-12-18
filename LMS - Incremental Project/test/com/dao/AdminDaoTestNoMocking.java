package com.dao;

import com.dao.impl.AdminDaoImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AdminDaoTestNoMocking {
    AdminDao dao=new AdminDaoImpl();
    @Test
    public void getCourseInfo(){
        Assertions.assertEquals(12,dao.getCourseInfo().size());
    }
}
