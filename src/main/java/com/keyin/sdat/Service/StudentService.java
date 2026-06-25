package com.keyin.sdat.Service;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @org.springframework.beans.factory.annotation.Autowired
    private com.keyin.sdat.Repository.StudentRepository studentRepository;

    public java.util.List<com.keyin.sdat.Model.Student> getAllStudents() {
        return (java.util.List<com.keyin.sdat.Model.Student>) studentRepository.findAll();
    }

    public com.keyin.sdat.Model.Student saveStudent(com.keyin.sdat.Model.Student student) {
        return studentRepository.save(student);
    }

    public com.keyin.sdat.Model.Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    

}
