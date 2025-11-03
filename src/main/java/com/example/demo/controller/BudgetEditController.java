package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import com.example.demo.entity.Budget;
import com.example.demo.form.BudgetForm;
import com.example.demo.service.BudgetEditService;



@Controller
@RequestMapping("/budgetEdit")
public class BudgetEditController {

    private final BudgetEditService budgetEditService;

    public BudgetEditController(BudgetEditService budgetEditService) {
        this.budgetEditService = budgetEditService;
    }

    /**
     * 編集画面表示
     */
    @GetMapping("/{id}")
    public String editBudget(@PathVariable("id") Integer id, Model model) {
        // IDに基づいてデータを取得
        Budget budget = budgetEditService.search(id);

        // Budget → BudgetForm に変換
        BudgetForm form = new BudgetForm();
        form.setId(budget.getId());
        form.setBudgetName(budget.getBudgetName());
        form.setAmount(budget.getAmount());
        form.setDate(budget.getDate());
        form.setDeleteFlg(budget.isDeleteFlg());

        // データをモデルに追加
        model.addAttribute("budgetForm", form);

        return "budgetEdit";
    }
    
}
	

