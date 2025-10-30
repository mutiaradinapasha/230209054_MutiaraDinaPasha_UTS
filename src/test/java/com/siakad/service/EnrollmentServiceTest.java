package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Enrollment;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class EnrollmentServiceTest {

    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    private NotificationService notificationService;
    private GradeCalculator gradeCalculator;
    private EnrollmentService enrollmentService;

    @BeforeEach
    void setUp() {
        studentRepository = mock(StudentRepository.class);
        courseRepository = mock(CourseRepository.class);
        notificationService = mock(NotificationService.class);
        gradeCalculator = mock(GradeCalculator.class);

        enrollmentService = new EnrollmentService(
                studentRepository, courseRepository, notificationService, gradeCalculator
        );
    }

    @Test
    void testEnrollCourse_Success() {
        Student student = new Student("SMUTI", "Muti", "muti@mail.com", "TI", 3, 3.2, "ACTIVE");
        Course course = new Course("IF101", "Pemrograman", 3, 40, 30, "Dr. Ara");

        when(studentRepository.findById("SMUTI")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("SMUTI", "IF101")).thenReturn(true);

        Enrollment result = enrollmentService.enrollCourse("SMUTI", "IF101");

        assertNotNull(result);
        assertEquals("SMUTI", result.getStudentId());
        assertEquals("IF101", result.getCourseCode());
        assertEquals("APPROVED", result.getStatus());
        verify(courseRepository).update(any(Course.class));
        verify(notificationService).sendEmail(eq("muti@mail.com"), anyString(), contains("Pemrograman"));
    }

    @Test
    void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("SARA404")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () -> enrollmentService.enrollCourse("SARA404", "IF101"));
    }

    @Test
    void testEnrollCourse_StudentSuspended() {
        Student student = new Student("SARA", "Ara", "ara@mail.com", "SI", 2, 2.1, "SUSPENDED");
        when(studentRepository.findById("SARA")).thenReturn(student);
        assertThrows(EnrollmentException.class, () -> enrollmentService.enrollCourse("SARA", "IF101"));
    }

    @Test
    void testEnrollCourse_CourseNotFound() {
        Student student = new Student("SMUTI", "Muti", "muti@mail.com", "TI", 4, 3.0, "ACTIVE");
        when(studentRepository.findById("SMUTI")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF404")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () -> enrollmentService.enrollCourse("SMUTI", "IF404"));
    }

    @Test
    void testEnrollCourse_CourseFull() {
        Student student = new Student("SARA", "Ara", "ara@mail.com", "SI", 4, 3.0, "ACTIVE");
        Course course = new Course("IF102", "Basis Data", 3, 30, 30, "Dr. Muti");

        when(studentRepository.findById("SARA")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF102")).thenReturn(course);

        assertThrows(CourseFullException.class, () -> enrollmentService.enrollCourse("SARA", "IF102"));
    }

    @Test
    void testEnrollCourse_PrerequisiteNotMet() {
        Student student = new Student("SARA", "Ara", "ara@mail.com", "SI", 5, 3.0, "ACTIVE");
        Course course = new Course("IF103", "Jaringan", 3, 30, 25, "Dr. Muti");

        when(studentRepository.findById("SARA")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF103")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("SARA", "IF103")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () -> enrollmentService.enrollCourse("SARA", "IF103"));
    }

    @Test
    void testValidateCreditLimit_Valid() {
        Student student = new Student("SMUTI", "Muti", "muti@mail.com", "TI", 2, 3.5, "ACTIVE");

        when(studentRepository.findById("SMUTI")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(3.5)).thenReturn(24);

        boolean result = enrollmentService.validateCreditLimit("SMUTI", 20);
        assertTrue(result);
    }

    @Test
    void testValidateCreditLimit_Invalid() {
        Student student = new Student("SARA", "Ara", "ara@mail.com", "SI", 3, 2.0, "ACTIVE");

        when(studentRepository.findById("SARA")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(2.0)).thenReturn(18);

        boolean result = enrollmentService.validateCreditLimit("SARA", 20);
        assertFalse(result);
    }

    @Test
    void testValidateCreditLimit_StudentNotFound() {
        when(studentRepository.findById("SARA404")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () -> enrollmentService.validateCreditLimit("SARA404", 10));
    }

    @Test
    void testDropCourse_Success() {
        Student student = new Student("SMUTI", "Muti", "muti@mail.com", "TI", 3, 2.8, "ACTIVE");
        Course course = new Course("IF104", "AI Dasar", 3, 40, 35, "Dr. Ara");

        when(studentRepository.findById("SMUTI")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF104")).thenReturn(course);

        enrollmentService.dropCourse("SMUTI", "IF104");

        verify(courseRepository).update(any(Course.class));
        verify(notificationService).sendEmail(eq("muti@mail.com"), anyString(), contains("AI Dasar"));
    }

    @Test
    void testDropCourse_StudentNotFound() {
        when(studentRepository.findById("SARA404")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () -> enrollmentService.dropCourse("SARA404", "IF104"));
    }

    @Test
    void testDropCourse_CourseNotFound() {
        Student student = new Student("SMUTI", "Muti", "muti@mail.com", "TI", 3, 3.0, "ACTIVE");

        when(studentRepository.findById("SMUTI")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF999")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () -> enrollmentService.dropCourse("SMUTI", "IF999"));
    }
}