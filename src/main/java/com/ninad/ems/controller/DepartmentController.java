package com.ninad.ems.controller;

import com.ninad.ems.model.Department;
import com.ninad.ems.service.DepartmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("departments")
public class DepartmentController
{
    private DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService)
    {
        this.departmentService = departmentService;
    }

    @GetMapping
    public String listDepartments(Model model)
    {
        model.addAttribute("department", departmentService.getAll());
        return "department-list";
    }

    @GetMapping("/new")
    public String showForm(Model model)
    {
        model.addAttribute("department", new Department());
        return "department-form";
    }

    @PostMapping
    public String saveDepartment(@ModelAttribute("department") Department department)
    {
        departmentService.saveDepartment(department);
        return "redirect:/departments";
    }

    @GetMapping("/edit/{id}")
    public String editDepartment(@PathVariable int id, Model model)
    {
        model.addAttribute("department", departmentService.getDepartmentById(id));
        return "department-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable int id)
    {
        departmentService.deleteDepartment(id);
        return "redirect:/departments";
    }

}
