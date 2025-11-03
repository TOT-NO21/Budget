package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Budget;
import com.example.demo.form.BudgetForm;
import com.example.demo.mapper.BudgetMapper;

@Service
public class BudgetRegisterService {

    private final BudgetMapper budgetMapper;

    // コンストラクタインジェクションの使用
    public BudgetRegisterService(BudgetMapper budgetMapper) {
        this.budgetMapper = budgetMapper;
    }

    /**
     * 支出を登録する
     * @param budgetForm 登録する支出情報（フォームオブジェクト）
     */
    public void register(BudgetForm budgetForm) {
        // BudgetFormからBudgetエンティティへの変換
        Budget budget = new Budget();
        budget.setBudgetName(budgetForm.getBudgetName());
        budget.setAmount(budgetForm.getAmount());
        budget.setDate(budgetForm.getDate());
        budget.setDeleteFlg(false);

        budgetMapper.insertOne(budget);
    }
}