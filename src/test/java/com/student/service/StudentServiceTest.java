package com.student.service;

import com.student.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService();
    }

    @Test
    void testGetAllStudents() {
        assertEquals(2, service.getAllStudents().size());
    }

    @Test
    void testGetStudentById() {
        Student student = service.getStudentById(1);

        assertNotNull(student);
        assertEquals("Sanjay", student.getName());
    }

    @Test
    void testAddStudent() {
        Student student = new Student(3, "Rahul", "CSE");

        assertTrue(service.addStudent(student));
        assertEquals(3, service.getAllStudents().size());
    }

    @Test
    void testUpdateStudent() {
        Student student = new Student(1, "Sanjay Kumar", "AI");

        assertTrue(service.updateStudent(1, student));
        assertEquals("AI", service.getStudentById(1).getBranch());
    }

    @Test
    void testDeleteStudent() {
        assertTrue(service.deleteStudent(1));
        assertNull(service.getStudentById(1));
    }

    @Test
    void testStudentNotFound() {
        assertNull(service.getStudentById(100));
    }

    @Test
    void testDuplicateStudent() {
        Student student = new Student(1, "Rahul", "CSE");

        assertFalse(service.addStudent(student));
    }

    @Test
    void testDeleteInvalidStudent() {
        assertFalse(service.deleteStudent(100));
    }
}