package com.xmldemo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(locations = "classpath:SpringContext.xml")
public class StudentBeanTest {

    @Autowired
    private StudentBean studentBean;

    @Test
    public void testStudentBeanCreation() {

        assertNotNull(studentBean);

    }

    @Test
    public void testStudentName() {

        assertEquals("Gagan", studentBean.getName());

    }
}
