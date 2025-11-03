package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Budget;
import com.example.demo.form.BudgetForm;
import com.example.demo.mapper.BudgetMapper;


@Service
public class BudgetEditService {

    private final BudgetMapper budgetMapper;

    // コンストラクタインジェクション
    public BudgetEditService(BudgetMapper budgetMapper) {
        this.budgetMapper = budgetMapper;
    }

    /**
     * 支出を更新する
     * @param budgetForm 更新する支出情報（フォームオブジェクト）
     */
    public void update(BudgetForm budgetForm) {
        // BudgetFormからBudgetエンティティへの変換
        Budget budget = new Budget();
        budget.setId(budgetForm.getId()); 
        budget.setBudgetName(budgetForm.getBudgetName());
        budget.setAmount(budgetForm.getAmount());
        budget.setDate(budgetForm.getDate());
        budget.setDeleteFlg(false); 

        budgetMapper.update(budget);
    }
    
    public Budget search(Integer id) {
        return budgetMapper.search(id);
    }


}

