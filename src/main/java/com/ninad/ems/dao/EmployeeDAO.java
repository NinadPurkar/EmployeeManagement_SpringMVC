package com.ninad.ems.dao;

import com.ninad.ems.model.Employee;

import java.util.List;

public interface EmployeeDAO
{
    void saveEmployee(Employee employee);
    Employee getEmployeeById(int id);
    List<Employee> getALLEmployees();
    void updateEmployee(Employee employee);
    void deleteEmployee(int id);
}
