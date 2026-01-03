package com.studentManagement.studentManagement.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
//it brings all the beans wheich are required for tests
class studentserviceTest {
    @Autowired
    studentservice studentservice;
    @Test
    public void testIsEmailValid(){
        boolean value=studentservice.isEmailValid("arzoo@gmail.com");
        assertTrue(value);
    }
    @Test
    public void testIsEmailValidForNull(){
        boolean value=studentservice.isEmailValid(null);
        assertFalse(value);
    }

    @Test
    public void testAddition(){
        int ans=studentservice.Addition(2,3);
        assertEquals(5,ans);
    }

}