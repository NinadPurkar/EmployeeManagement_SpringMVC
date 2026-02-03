package com.ninad.ems.service;

import com.ninad.ems.dao.EmployeeDAO;
import com.ninad.ems.dao.EmployeeDAOImpl;
import com.ninad.ems.model.Employee;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService
{

    private EmployeeDAO employeeDAO;

    private int incremental_counter =0;

    public EmployeeServiceImpl(EmployeeDAO employeeDAO)
    {
        this.employeeDAO = employeeDAO;
    }
    @Override
    public void saveEmployee(Employee employee)
    {
            if (employee.getId() ==0) {
                incremental_counter++;
                employee.setId(incremental_counter);
                employeeDAO.saveEmployee(employee);
            }
            employeeDAO.updateEmployee(employee);
    }

    @Override
    public Employee getEmployeeById(int id)
    {
       return employeeDAO.getEmployeeById(id);
    }

    @Override
    public List<Employee> getAll() {
        return employeeDAO.getALLEmployees();
    }

    @Override
    public void updateEmployee(Employee employee)
    {
        employeeDAO.updateEmployee(employee);

    }

    @Override
    public void deleteEmployee(int id)
    {
        employeeDAO.deleteEmployee(id);

    }
}
