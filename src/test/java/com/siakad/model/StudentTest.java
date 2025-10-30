package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    void testSetterAndGetter() {
        Student s = new Student();
        s.setStudentId("SMUTI");
        s.setName("Muti");
        s.setEmail("muti@mail.com");
        s.setMajor("TI");
        s.setSemester(4);
        s.setGpa(3.1);
        s.setAcademicStatus("ACTIVE");

        assertEquals("SMUTI", s.getStudentId());
        assertEquals("Muti", s.getName());
        assertEquals("muti@mail.com", s.getEmail());
        assertEquals("TI", s.getMajor());
        assertEquals(4, s.getSemester());
        assertEquals(3.1, s.getGpa(), 0.001);
        assertEquals("ACTIVE", s.getAcademicStatus());
    }

    @Test
    void testConstructorWithParameters() {
        Student s = new Student("SARA", "Ara", "ara@mail.com", "SI", 2, 2.5, "PROBATION");

        assertEquals("SARA", s.getStudentId());
        assertEquals("Ara", s.getName());
        assertEquals("ara@mail.com", s.getEmail());
        assertEquals("SI", s.getMajor());
        assertEquals(2, s.getSemester());
        assertEquals(2.5, s.getGpa(), 0.001);
        assertEquals("PROBATION", s.getAcademicStatus());
    }
}