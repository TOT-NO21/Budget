package com.example.demo.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;

import com.example.demo.entity.Budget;






@Mapper
public interface BudgetMapper {

	public void insertOne(Budget budget);     

	public void update(Budget budget);

	public List<Budget> searchAll();

	public void delete(Integer id);
	
	public Budget search(Integer id);
	}

