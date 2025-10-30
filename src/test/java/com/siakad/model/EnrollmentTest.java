package com.siakad.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class EnrollmentTest {

    @Test
    void testSetterGetter() {
        Enrollment e = new Enrollment();
        LocalDateTime now = LocalDateTime.now();

        e.setEnrollmentId("E001");
        e.setStudentId("SMUTI");
        e.setCourseCode("IF101");
        e.setEnrollmentDate(now);
        e.setStatus("APPROVED");

        assertEquals("E001", e.getEnrollmentId());
        assertEquals("SMUTI", e.getStudentId());
        assertEquals("IF101", e.getCourseCode());
        assertEquals(now, e.getEnrollmentDate());
        assertEquals("APPROVED", e.getStatus());
    }

    @Test
    void testConstructor() {
        LocalDateTime date = LocalDateTime.of(2025, 10, 24, 10, 0);
        Enrollment e = new Enrollment("E002", "SARA", "IF102", date, "PENDING");

        assertEquals("E002", e.getEnrollmentId());
        assertEquals("SARA", e.getStudentId());
        assertEquals("IF102", e.getCourseCode());
        assertEquals(date, e.getEnrollmentDate());
        assertEquals("PENDING", e.getStatus());
    }

    @Test
    void testChangeStatus() {
        Enrollment e = new Enrollment();
        e.setStatus("PENDING");

        e.setStatus("APPROVED");
        assertEquals("APPROVED", e.getStatus());

        e.setStatus("REJECTED");
        assertEquals("REJECTED", e.getStatus());
    }

    @Test
    void testNullValues() {
        Enrollment e = new Enrollment();
        e.setEnrollmentId(null);
        e.setStudentId(null);
        e.setCourseCode(null);
        e.setEnrollmentDate(null);
        e.setStatus(null);

        assertNull(e.getEnrollmentId());
        assertNull(e.getStudentId());
        assertNull(e.getCourseCode());
        assertNull(e.getEnrollmentDate());
        assertNull(e.getStatus());
    }
}