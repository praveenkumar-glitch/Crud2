package com.example.crud2.Service;
import com.example.crud2.Model.Student;

import java.util.List;

public interface StudentService {
    public String addStudent(Student s);
    public List<Student> getAllStudent();
    public Student getOneStudent(int id);
    public String updateStudent(int id, Student s);
    public String deleteStudent(int id,Student s);
}
