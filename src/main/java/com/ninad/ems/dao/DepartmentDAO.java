package com.ninad.ems.dao;

import com.ninad.ems.model.Department;

import java.util.List;

public interface DepartmentDAO
{
    void saveDepartment(Department department);
    Department getDepartmentById(int id);
    List<Department> getAllDepartment();
    void updateDepartment(Department department);
    void deleteDepartment(int id);
}
