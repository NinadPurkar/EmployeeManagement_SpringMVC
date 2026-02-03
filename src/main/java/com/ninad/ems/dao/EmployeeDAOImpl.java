package com.ninad.ems.dao;

import com.ninad.ems.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO
{
    // intially just mantaining and save employee in Arraylist

    ArrayList<Employee> employeeArrayList = new ArrayList<>();

    @Override
    public void saveEmployee(Employee employee)
    {
        employeeArrayList.add(employee);
    }

    @Override
    public Employee getEmployeeById(int id)
    {
        return employeeArrayList.stream()
                                .filter(e -> e.getId() == id)
                                .findFirst()
                                .orElse(null);
    }

    @Override
    public List<Employee> getALLEmployees()
    {
        return employeeArrayList;
    }


    @Override
    public void updateEmployee(Employee employee)
    {
            deleteEmployee(employee.getId());
            saveEmployee(employee);
    }

    @Override
    public void deleteEmployee(int id)
    {
        employeeArrayList.removeIf(e->e.getId() == id);
    }
}
