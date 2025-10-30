package com.siakad.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionTest {

    @Test
    void testCourseFullExceptionMessageOnly() {
        CourseFullException ex = new CourseFullException("Kelas penuh");
        assertEquals("Kelas penuh", ex.getMessage());
    }

    @Test
    void testCourseFullExceptionWithCause() {
        Throwable cause = new Throwable("Alasan internal");
        CourseFullException ex = new CourseFullException("Kelas penuh", cause);
        assertEquals("Kelas penuh", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }

    @Test
    void testCourseNotFoundException() {
        CourseNotFoundException ex = new CourseNotFoundException("Tidak ditemukan");
        assertEquals("Tidak ditemukan", ex.getMessage());
    }

    @Test
    void testCourseNotFoundExceptionWithCause() {
        Throwable cause = new Throwable("DB error");
        CourseNotFoundException ex = new CourseNotFoundException("Tidak ditemukan", cause);
        assertEquals("Tidak ditemukan", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }

    @Test
    void testEnrollmentException() {
        EnrollmentException ex = new EnrollmentException("Gagal mendaftar");
        assertEquals("Gagal mendaftar", ex.getMessage());
    }

    @Test
    void testEnrollmentExceptionWithCause() {
        Throwable cause = new Throwable("Timeout");
        EnrollmentException ex = new EnrollmentException("Gagal mendaftar", cause);
        assertEquals("Gagal mendaftar", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }

    @Test
    void testPrerequisiteNotMetException() {
        PrerequisiteNotMetException ex = new PrerequisiteNotMetException("Prasyarat tidak terpenuhi");
        assertEquals("Prasyarat tidak terpenuhi", ex.getMessage());
    }

    @Test
    void testPrerequisiteNotMetExceptionWithCause() {
        Throwable cause = new Throwable("Nilai C di prerequisite");
        PrerequisiteNotMetException ex = new PrerequisiteNotMetException("Prasyarat tidak terpenuhi", cause);
        assertEquals("Prasyarat tidak terpenuhi", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }

    @Test
    void testStudentNotFoundException() {
        StudentNotFoundException ex = new StudentNotFoundException("Mahasiswa tidak ditemukan");
        assertEquals("Mahasiswa tidak ditemukan", ex.getMessage());
    }

    @Test
    void testStudentNotFoundExceptionWithCause() {
        Throwable cause = new Throwable("Database error");
        StudentNotFoundException ex = new StudentNotFoundException("Mahasiswa tidak ditemukan", cause);
        assertEquals("Mahasiswa tidak ditemukan", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}
