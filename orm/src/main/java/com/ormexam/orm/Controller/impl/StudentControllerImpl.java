package com.ormexam.orm.Controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ormexam.orm.Controller.IStudentController;
import com.ormexam.orm.Entities.Student;
import com.ormexam.orm.Services.IStudentService;

@RestController
@RequestMapping("/api/student")
public class StudentControllerImpl implements IStudentController {
  @Autowired
  private IStudentService studentService;

  @PostMapping("/save")
  @ResponseStatus(HttpStatus.OK)
  @Override
  public Student saveStudent(@RequestBody Student student) {

    return studentService.saveStudent(student);
  }

  @GetMapping("/get-all")
  @Override
  public List<Student> getAllStudents() {
    return studentService.getAllStudents();
  }

  @GetMapping("/get/{id}")
  public Student getById(@PathVariable(name = "id") int id) {
    return studentService.getById(id);
  }

}
