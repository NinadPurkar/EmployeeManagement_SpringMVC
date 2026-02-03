package com.ninad.ems.service;

import com.ninad.ems.model.Employee;
import java.util.List;

public interface EmployeeService {
    void saveEmployee(Employee employee);
    Employee getEmployeeById(int id);
    List<Employee> getAll();
    void updateEmployee(Employee employee);
    void deleteEmployee(int id);
}
