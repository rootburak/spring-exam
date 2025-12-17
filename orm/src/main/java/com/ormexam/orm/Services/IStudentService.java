package com.ormexam.orm.Services;

import java.util.List;

import com.ormexam.orm.Entities.Student;

public interface IStudentService {
  public Student saveStudent(Student student);

  public List<Student> getAllStudents();

  public Student getById(int id);
}
