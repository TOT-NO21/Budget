package com.example.demo.entity;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;


import lombok.Data;



@Data
public class Budget {

	 /**
     * ID
     */
    private Integer id;

    /**
     * 支出項目
     */
    private String budgetName;

    /**
     * 支出金額
     */
    private Integer amount;

    /**
     * 支出日
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    /**
     * 削除フラグ
     */
    private boolean deleteFlg;
    
}
