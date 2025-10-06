package com.example.employeedemo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.employeedemo.Service.EmployeeService;
import com.example.employeedemo.model.Employee;
import org.springframework.ui.Model;



@Controller
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;

    
    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("employee", new Employee());
        return "index";
    }
  
    @PostMapping("/add")
    public String addEmployee(@ModelAttribute Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/displayAll";
    }

    @GetMapping("/displayAll")
    @ResponseBody
    public List<Employee> displayAll() {
        return employeeService.getAllemployeesdata();
    }

   @GetMapping("/display/{id}")
    @ResponseBody
    public Employee displayById(@PathVariable String id) {
        return employeeService.getEmployeeById(id);
    }
}


