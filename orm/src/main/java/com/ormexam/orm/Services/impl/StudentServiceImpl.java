package com.ormexam.orm.Services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ormexam.orm.Entities.Student;
import com.ormexam.orm.Repository.StudentRepository;
import com.ormexam.orm.Services.IStudentService;

/**
 * StudentServiceImpl
 */
@Service
public class StudentServiceImpl implements IStudentService {

  @Autowired
  private StudentRepository studentRepository;

  @Override
  public Student saveStudent(Student student) {
    return studentRepository.save(student);
  }

  @Override
  public List<Student> getAllStudents() {
    return studentRepository.findAll();
  }

  public Student getById(int id) {
    Optional<Student> opt = studentRepository.findById(id);
    if (!opt.isEmpty()) {
      return opt.get();
    }
    return null;
  }

}
