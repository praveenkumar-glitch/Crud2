package com.example.crud2.Service;

import com.example.crud2.Model.Student;
import com.example.crud2.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StuServiceImpl implements StudentService{
    @Autowired
    StudentRepo repo;

    @Override
    public String addStudent(Student s) {
        repo.saveMethod("insert",s.getId(),s.getName(),s.getAge(),s.getPlace());
        return "Student added successfully";
    }

    @Override
    public List<Student> getAllStudent() {
        return repo.findAllmethod("selectall");
    }

    @Override
    public Student getOneStudent(int id) {
        return repo.findbyIdMethod("selectbyid",id);
    }

    @Override
    public String updateStudent(int id, Student s) {
        Student stu=repo.findById(id).orElse(null);
        if(stu!=null){
            s.setAge(stu.getAge());
            s.setPlace(stu.getPlace());
            repo.updateMethod("update",s.getName(),s.getAge(),s.getPlace());
            return "Student updated successfully";
        }
        return "Id not found";
    }

    @Override
    public String deleteStudent(int id,Student s) {
        Student stu=repo.findById(id).orElse(null);
        if(stu!=null){
            repo.deletebyIdMethod("delete",id);
            return "Student deleted successfully";
        }
        return "No Id found";

    }
}
