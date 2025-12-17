package com.exercise.Repasitory;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;
import com.exercise.Model.Employee;

@Repository
public class EmployeeRepository {


  private List<Employee> employeesList = new ArrayList<>(); 
  private List<Employee> getEmployees(){
   
   if(employeesList.isEmpty())
    {
    employeesList.add(new Employee(1, "burak", "eren"));
    employeesList.add(new Employee(2, "emre", "eren"));
    employeesList.add(new Employee(3, "yiğit", "eren"));
    return employeesList;
    }
    return employeesList;
  }

  public List<Employee> allEmplooyes(){
    return getEmployees();
  }
  public Employee emplooyeById(String id){
   int target;
    try {
        target = Integer.parseInt(id);
    } catch (NumberFormatException e) {
        return null; 
    }

    for (Employee employee : employeesList) {
        if (employee.getId() == target) {
            return employee;
        }
    }
    return null; 
  }

  public Employee newEmployee(Employee emp){
      employeesList.add(emp);
      return emp;
  }

  public Employee deleteEmployee(int eid){
    Employee emp = null;
    for (Employee employee : employeesList) {
      if(employee.getId() == eid){
        emp = employee;
        break;
      }
    }
    employeesList= employeesList.stream().filter(empp -> empp.getId()!=eid).collect(Collectors.toList());
   return emp;
  }

public Employee updateEmployee(Employee emp) {
    for (int i = 0; i < employeesList.size(); i++) {
        if (employeesList.get(i).getId() == emp.getId()) {
            employeesList.set(i, emp);
            return emp;
        }
    }
    return null; 
}

}
