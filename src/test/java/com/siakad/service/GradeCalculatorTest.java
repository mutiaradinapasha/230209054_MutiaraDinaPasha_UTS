package com.siakad.service;

import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk GradeCalculator
 * Fokus: Meningkatkan branch coverage tanpa menyebabkan kegagalan build
 */
class GradeCalculatorTest {

    private final GradeCalculator gradeCalculator = new GradeCalculator();

    // ---------- TEST UNTUK calculateGPA() ----------

    @Test
    void testCalculateGPA_ValidGrades() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 4.0),
                new CourseGrade("CS102", 2, 3.0),
                new CourseGrade("CS103", 3, 3.5)
        );

        double gpa = gradeCalculator.calculateGPA(grades);
        // (3*4.0 + 2*3.0 + 3*3.5) / 8 = 3.56
        assertEquals(3.56, gpa, 0.01);
    }

    @Test
    void testCalculateGPA_InvalidGradePoint_ThrowsException() {
        List<CourseGrade> grades = Collections.singletonList(
                new CourseGrade("CS104", 3, 4.5)
        );
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_NullList_ReturnsZero() {
        assertEquals(0.0, gradeCalculator.calculateGPA(null));
    }

    @Test
    void testCalculateGPA_EmptyList_ReturnsZero() {
        assertEquals(0.0, gradeCalculator.calculateGPA(Collections.emptyList()));
    }

    @Test
    void testCalculateGPA_ZeroCredit_ReturnsZero() {
        List<CourseGrade> grades = Collections.singletonList(
                new CourseGrade("CS000", 0, 3.5)
        );
        assertEquals(0.0, gradeCalculator.calculateGPA(grades));
    }

    // ---------- TEST UNTUK determineAcademicStatus() ----------

    @Test
    void testDetermineAcademicStatus_Semester1_Active() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.5, 1));
    }

    @Test
    void testDetermineAcademicStatus_Semester1_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(1.9, 2));
    }

    @Test
    void testDetermineAcademicStatus_Semester3_Active() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.3, 3));
    }

    @Test
    void testDetermineAcademicStatus_Semester3_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.1, 3));
    }

    @Test
    void testDetermineAcademicStatus_Semester3_Suspended() {
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.8, 3));
    }

    @Test
    void testDetermineAcademicStatus_Semester5_Active() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(3.0, 6));
    }

    @Test
    void testDetermineAcademicStatus_Semester5_Probation() {
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.2, 5));
    }

    @Test
    void testDetermineAcademicStatus_Semester5_Suspended() {
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.5, 8));
    }

    @Test
    void testDetermineAcademicStatus_InvalidGPA_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                gradeCalculator.determineAcademicStatus(4.5, 3));
    }

    @Test
    void testDetermineAcademicStatus_InvalidSemester_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                gradeCalculator.determineAcademicStatus(3.0, 0));
    }

    // ---------- TEST UNTUK calculateMaxCredits() ----------

    @Test
    void testCalculateMaxCredits_HighGPA_Returns24() {
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.5));
    }

    @Test
    void testCalculateMaxCredits_MidGPA_Returns21() {
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.8));
    }

    @Test
    void testCalculateMaxCredits_LowGPA_Returns18() {
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.2));
    }

    @Test
    void testCalculateMaxCredits_VeryLowGPA_Returns15() {
        assertEquals(15, gradeCalculator.calculateMaxCredits(1.5));
    }

    @Test
    void testCalculateMaxCredits_InvalidGPA_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateMaxCredits(-1.0));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateMaxCredits(4.5));
    }

    @Test
    void testCalculateMaxCredits_BoundaryValues() {
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.0));
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.5));
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.0));
    }
}
