package com.siakad.stub;

import com.siakad.model.Course;
import com.siakad.model.Student;
import com.siakad.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Stub sederhana untuk simulasi repository mahasiswa (tanpa DB)
 */
public class StudentRepositoryStub implements StudentRepository {

    @Override
    public Student findById(String studentId) {
        if (studentId.equals("SMUTI")) {
            return new Student("SMUTI", "Muti", "muti@mail.com", "TI", 3, 3.4, "ACTIVE");
        } else if (studentId.equals("SARA")) {
            return new Student("SARA", "Ara", "ara@mail.com", "SI", 2, 2.0, "PROBATION");
        } else if (studentId.equals("SARA2")) {
            return new Student("SARA2", "Ara", "ara2@mail.com", "SI", 4, 1.8, "SUSPENDED");
        }
        return null;
    }

    @Override
    public void update(Student student) {
        // Tidak menyimpan data sungguhan
    }

    @Override
    public List<Course> getCompletedCourses(String studentId) {
        List<Course> completed = new ArrayList<>();
        if (studentId.equals("SMUTI")) {
            completed.add(new Course("IF101", "Pemrograman Dasar", 3, 40, 35, "Dr. Ara"));
        }
        return completed;
    }
}