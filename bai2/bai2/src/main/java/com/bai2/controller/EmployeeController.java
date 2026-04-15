package com.bai2.controller;

import com.bai2.model.EmployeeDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {
    @PostMapping("/hr/add-employee")
    //public String saveEmployee(
    //    @Valid @ModelAttribute("employee") EmployeeDto employee,
    //    Model model,
    //    BindingResult bindingResult)
    //BindingResult phải đứng ngay sau object được validate
    public String saveEmployee(@Valid @ModelAttribute("employee") EmployeeDTO employee, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "employee-form";
        }
        return "redirect:/hr/success";
    }
}
