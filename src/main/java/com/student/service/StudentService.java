package com.student.service;

import com.student.model.Student;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class StudentService {

    private final Map<Integer, Student> students =
            new ConcurrentHashMap<>();

    public StudentService() {
        students.put(1, new Student(1, "Sanjay", "CSE"));
        students.put(2, new Student(2, "Aman", "ECE"));
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public Student getStudentById(int id) {
        return students.get(id);
    }

    public boolean addStudent(Student student) {
        return students.putIfAbsent(
                student.getId(), student) == null;
    }

    public boolean updateStudent(int id, Student student) {
        student.setId(id);
        return students.replace(id, student) != null;
    }

    public boolean deleteStudent(int id) {
        return students.remove(id) != null;
    }
}