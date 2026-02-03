package com.ninad.ems.controller;

import com.ninad.ems.model.Employee;
import com.ninad.ems.service.EmployeeService;
import com.ninad.ems.service.EmployeeServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController
{
    private EmployeeService employeeService;

    // inject via constructor or Autowired
    public EmployeeController(EmployeeService employeeService)
    {
        this.employeeService = employeeService;
    }

    @GetMapping
    public String listEmployee(Model model)
    {
        model.addAttribute("employees",employeeService.getAll());
        return "employee-list";// jsp page
    }

    @GetMapping("/new")
    public String showForm(Model model)
    {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @PostMapping
    public String saveEmployee(@ModelAttribute("employee")Employee employee)
    {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }
    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable("id") int id, Model model)
    {
        model.addAttribute("employee", employeeService.getEmployeeById(id));
        return "employee-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable("id") int id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }

}
