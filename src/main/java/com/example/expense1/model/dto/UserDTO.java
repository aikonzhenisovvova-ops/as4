package com.example.expense1.model.dto;


import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String title;
    private String category;
    private Double amount;
    private LocalDate expenseDate;






}