package com.ninad.ems.dao;

import com.ninad.ems.model.Department;

import java.util.ArrayList;
import java.util.List;

public class DepartmentDAOImpl implements  DepartmentDAO
{

    ArrayList<Department> departmentArrayList = new ArrayList<>();

    @Override
    public void saveDepartment(Department department)
    {
        departmentArrayList.add(department);
    }

    @Override
    public Department getDepartmentById(int id)
    {
        return departmentArrayList.stream()
                .filter(dept -> dept.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Department> getAllDepartment()
    {
        return departmentArrayList;
    }

    @Override
    public void updateDepartment(Department department)
    {
        deleteDepartment(department.getId());
        saveDepartment(department);
    }

    @Override
    public void deleteDepartment(int id)
    {
        departmentArrayList.removeIf(dept ->dept.getId() == id);
    }
}
