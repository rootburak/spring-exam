
package com.exercise.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exercise.Model.Employee;
import com.exercise.Repasitory.EmployeeRepository;

@Service
public class EmployeeService {

  @Autowired
  private EmployeeRepository repo;

  public List<Employee> allEmployees() {
    return repo.allEmplooyes();
  }

  public Employee getEmployeeById(String id){
    return repo.emplooyeById(id);
  }

  public Employee newEmployee(Employee em){
    return repo.newEmployee(em);
  }

  public Employee deletEmployee(int id){
    return repo.deleteEmployee(id);
  }

  public Employee updateEmployee(Employee emp){
    return repo.updateEmployee(emp);
  }

}
