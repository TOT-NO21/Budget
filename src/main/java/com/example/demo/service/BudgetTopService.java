package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Budget;
import com.example.demo.mapper.BudgetMapper;



@Service
public class BudgetTopService {
    private final BudgetMapper budgetMapper;

    // コンストラクタインジェクション
    public BudgetTopService(BudgetMapper budgetMapper) {
        this.budgetMapper = budgetMapper;
    }

    public List<Budget> searchAll() {
        return budgetMapper.searchAll();
    }

    public void delete(Integer id) {
       
        budgetMapper.delete(id);
    }
}
