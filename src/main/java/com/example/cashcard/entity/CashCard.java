package com.example.cashcard.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cash_cards")
public class CashCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private String owner;

    public CashCard() {
    }

    public CashCard(BigDecimal amount, String owner) {
        this.amount = amount;
        this.owner = owner;
    }

    public Long getId() {
        return id;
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