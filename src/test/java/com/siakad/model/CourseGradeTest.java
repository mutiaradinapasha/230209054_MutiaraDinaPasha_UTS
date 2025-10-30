package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseGradeTest {

    @Test
    void testSetterGetter() {
        CourseGrade cg = new CourseGrade();
        cg.setCourseCode("IF00A");
        cg.setCredits(3);
        cg.setGradePoint(4.0);

        assertEquals("IF00A", cg.getCourseCode());
        assertEquals(3, cg.getCredits());
        assertEquals(4.0, cg.getGradePoint());
    }

    @Test
    void testConstructor() {
        CourseGrade cg = new CourseGrade("IF00B", 4, 3.5);

        assertEquals("IF00B", cg.getCourseCode());
        assertEquals(4, cg.getCredits());
        assertEquals(3.5, cg.getGradePoint());
    }

    @Test
    void testGradePointConversionAtoE() {
        CourseGrade cgA = new CourseGrade("IF00A", 3, 4.0);
        CourseGrade cgB = new CourseGrade("IF00B", 3, 3.0);
        CourseGrade cgC = new CourseGrade("IF00C", 3, 2.0);
        CourseGrade cgD = new CourseGrade("IF00D", 3, 1.0);
        CourseGrade cgE = new CourseGrade("IF00E", 3, 0.0);

        assertTrue(cgA.getGradePoint() > cgB.getGradePoint());
        assertTrue(cgB.getGradePoint() > cgC.getGradePoint());
        assertTrue(cgC.getGradePoint() > cgD.getGradePoint());
        assertTrue(cgD.getGradePoint() > cgE.getGradePoint());
    }
}
