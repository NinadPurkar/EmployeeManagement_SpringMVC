package com.ninad.ems.service;


import com.ninad.ems.model.Department;

import java.util.List;

public interface DepartmentService
{
    void saveDepartment(Department department);
    Department getDepartmentById(int id);
    List<Department> getAll();
    void updateDepartment(Department department);
    void deleteDepartment(int id);
}
