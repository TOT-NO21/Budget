package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import com.example.demo.form.BudgetForm;
import com.example.demo.service.BudgetRegisterService;

@Controller
@RequestMapping("/budgetRegister")
public class BudgetRegisterController {

    private final BudgetRegisterService budgetRegisterService;

    public BudgetRegisterController(BudgetRegisterService budgetRegisterService) {
        this.budgetRegisterService = budgetRegisterService;
    }

    @GetMapping
    public String register(Model model) {
        model.addAttribute("budgetForm", new BudgetForm());
        return "budgetRegister";
    }

    @PostMapping
    public String registerSubmit(
        @Validated @ModelAttribute("budgetForm") BudgetForm budgetForm,
        BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return "budgetRegister";
        }

        budgetRegisterService.register(budgetForm);
        return "redirect:/budgetTop";
    }
}
