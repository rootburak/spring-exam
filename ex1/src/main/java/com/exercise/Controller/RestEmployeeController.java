package com.exercise.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.exercise.Model.Employee;
import com.exercise.Services.EmployeeService;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;




@RestController()
@RequestMapping("/employee")
public class RestEmployeeController {

  @Autowired
  private EmployeeService employeeService;

  @GetMapping("get-all")
  public List<Employee> getAllEmployees() {
    return employeeService.allEmployees();

  }
  @GetMapping(path = "/get-path/{id}")
  public Employee getEmployeeWithPath(@PathVariable(name = "id",required = true) String id ) {

    return employeeService.getEmployeeById(id);
  }
  @GetMapping(path="/get-with-param")
  public Employee getEmployeeWithParam(@RequestParam(name = "id") String param) {
      return employeeService.getEmployeeById(param);
  }

  @ResponseStatus(HttpStatus.OK)
  @PostMapping("/add")
  public Employee addEmployee(@RequestBody Employee employee) {
    
      return employeeService.newEmployee(employee);
  }

@DeleteMapping("/delete/{id}")
public Employee deleteEmployee(@PathVariable(name = "id") int id) {
    return employeeService.deletEmployee(id);
}

@PutMapping("/update")
public Employee updaEmployee(@RequestBody Employee emp) {
    
    return employeeService.updateEmployee(emp);
}
  
  
  

}
