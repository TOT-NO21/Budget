package com.example.demo.form;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class BudgetForm {

    private Integer id;
    
    @NotBlank(message = "{budgetName}")
    private String budgetName;

    @NotNull(message = "{amount}")
    @PositiveOrZero(message = "0以上の値を入力してください")
    private Integer amount;

    @NotNull(message = "{date}")
    @PastOrPresent(message = "今日以前の日付を入力してください")
    private LocalDate date;
    
    private boolean deleteFlg;
}