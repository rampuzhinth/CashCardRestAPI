package com.example.cashcard.exception;

public class CashCardNotFoundException
        extends RuntimeException {

    public CashCardNotFoundException(Long id) {
        super("CashCard not found with id: " + id);
    }
}