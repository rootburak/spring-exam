package com.ormexam.orm.Controller;

import java.util.List;

import com.ormexam.orm.Entities.Student;

public interface IStudentController {
  public Student saveStudent(Student student);

  public List<Student> getAllStudents();

  public Student getById(int id);
}
