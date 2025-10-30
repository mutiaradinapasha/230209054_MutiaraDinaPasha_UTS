package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class CourseTest {

    @Test
    void testSetterGetterAndConstructor() {
        Course c = new Course();
        c.setCourseCode("IF001");
        c.setCourseName("Algoritma");
        c.setCredits(3);
        c.setCapacity(30);
        c.setEnrolledCount(25);
        c.setLecturer("Dr. Muti");
        c.addPrerequisite("IF000");

        assertEquals("IF001", c.getCourseCode());
        assertEquals("Algoritma", c.getCourseName());
        assertEquals(3, c.getCredits());
        assertEquals(30, c.getCapacity());
        assertEquals(25, c.getEnrolledCount());
        assertEquals("Dr. Muti", c.getLecturer());
        assertTrue(c.getPrerequisites().contains("IF000"));
    }

    @Test
    void testParameterizedConstructor() {
        Course c = new Course("IF202", "PBO", 4, 25, 20, "Dr. Ara");

        assertEquals("IF202", c.getCourseCode());
        assertEquals("PBO", c.getCourseName());
        assertEquals(4, c.getCredits());
        assertEquals(25, c.getCapacity());
        assertEquals(20, c.getEnrolledCount());
        assertEquals("Dr. Ara", c.getLecturer());
        assertNotNull(c.getPrerequisites());
        assertTrue(c.getPrerequisites().isEmpty());
    }

    @Test
    void testAddMultiplePrerequisites() {
        Course c = new Course();
        c.addPrerequisite("IF101");
        c.addPrerequisite("IF102");
        c.addPrerequisite("IF103");

        List<String> prereqs = c.getPrerequisites();
        assertEquals(3, prereqs.size());
        assertTrue(prereqs.contains("IF101"));
        assertTrue(prereqs.contains("IF102"));
        assertTrue(prereqs.contains("IF103"));
    }
}