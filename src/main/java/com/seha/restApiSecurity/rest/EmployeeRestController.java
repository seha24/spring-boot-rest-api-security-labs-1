package com.seha.restApiSecurity.rest;

import com.seha.restApiSecurity.entity.Employee;
import com.seha.restApiSecurity.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

/*
    // --- used when we didn't have a service layer

    private EmployeeDAO employeeDAO;

    @Autowired
    public EmployeeRestController(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }
 */

    private final EmployeeService employeeService;

    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //Endpoint: Get /employees
    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    //Endpoint: Get /employees/{employeeId}
    @GetMapping("/employees/{employeeId}")
    public Employee findById(@PathVariable int employeeId){
        Employee employee = employeeService.findById(employeeId);

        if (employee == null)
            throw new RuntimeException("Employee with id " + employeeId + " is not found");

        return employee;
    }

    //Endpoint: Post /employees [add new employee]
    @PostMapping("/employees")
    public Employee save(@RequestBody Employee employee){

        //force insert of a new item instead of an update by setting the id to zero
        //even if the rest client send a JSON body with id different from zero
        employee.setId(0);

        //save and return the Employee obj with the updated id by the db
        return employeeService.save(employee);
    }

    //Endpoint: Put /employees  [update existing employee]
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee employee){

        //update and return the Employee obj
        return employeeService.save(employee);
    }

    //Endpoint: delete /employees
    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployeeById(@PathVariable int employeeId) {
        Employee employee1 = employeeService.findById(employeeId);

        if (employee1 == null)
            throw new RuntimeException("employee with id " + employeeId + "is not found!");

        employeeService.deleteById(employeeId);
        return "Employee with id " + employeeId + " is deleted!";
    }

}
