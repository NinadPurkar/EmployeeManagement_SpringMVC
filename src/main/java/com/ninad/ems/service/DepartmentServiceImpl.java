package com.ninad.ems.service;

import com.ninad.ems.dao.DepartmentDAO;
import com.ninad.ems.dao.DepartmentDAOImpl;
import com.ninad.ems.model.Department;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService
{
    DepartmentDAO departmentDAO;
    public DepartmentServiceImpl(DepartmentDAO departmentDAO)
    {
        this.departmentDAO = departmentDAO;
    }
    @Override
    public void saveDepartment(Department department)
    {
        departmentDAO.saveDepartment(department);

    }

    @Override
    public Department getDepartmentById(int id)
    {
        return departmentDAO.getDepartmentById(id);
    }

    @Override
    public List<Department> getAll()
    {
        return departmentDAO.getAllDepartment();
    }

    @Override
    public void updateDepartment(Department department)
    {
        departmentDAO.updateDepartment(department);

    }

    @Override
    public void deleteDepartment(int id)
    {
        departmentDAO.deleteDepartment(id);
    }
}
