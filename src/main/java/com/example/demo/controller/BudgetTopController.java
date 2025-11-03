package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Budget;
import com.example.demo.service.BudgetTopService;



@Controller
public class BudgetTopController{
    
  private final BudgetTopService budgetTopService;

// コンストラクタで依存関係を注入
public BudgetTopController(BudgetTopService budgetTopService) {
    this.budgetTopService = budgetTopService;
}
    // トップページ表示
    @GetMapping("/budgetTop")
    public String budgetTop(Model model) {
        List<Budget> budgetList = budgetTopService.searchAll();
        int totalAmount = budgetList.stream().mapToInt(Budget::getAmount).sum();

        model.addAttribute("budgetList", budgetList); 
        model.addAttribute("totalAmount", totalAmount);

        return "budgetTop"; 
    }

     /**
     * 削除処理
     */
  @PostMapping("/budgetTop/{id}/delete")
public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
    budgetTopService.delete(id);
    redirectAttributes.addFlashAttribute("message", "削除完了しました");
    return "redirect:/budgetTop";
}
        
    
}

