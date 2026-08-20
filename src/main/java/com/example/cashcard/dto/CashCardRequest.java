package com.example.cashcard.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class CashCardRequest {

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    @NotBlank
    private String owner;

    public CashCardRequest() {
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getOwner() {
        return owner;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }
}