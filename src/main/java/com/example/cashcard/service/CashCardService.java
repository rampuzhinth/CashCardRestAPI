package com.example.cashcard.service;

import com.example.cashcard.dto.CashCardRequest;
import com.example.cashcard.entity.CashCard;
import com.example.cashcard.exception.CashCardNotFoundException;
import com.example.cashcard.repository.CashCardRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CashCardService {

    private final CashCardRepository repository;

    public CashCardService(CashCardRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<CashCard> getAllCashCards() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public CashCard getCashCard(Long id) {

        return repository.findById(id)
                .orElseThrow(
                    () -> new CashCardNotFoundException(id)
                );
    }

    public CashCard createCashCard(
            CashCardRequest request) {

        CashCard cashCard =
                new CashCard(
                    request.getAmount(),
                    request.getOwner()
                );

        return repository.save(cashCard);
    }

    public CashCard updateCashCard(
            Long id,
            CashCardRequest request) {

        CashCard existing = getCashCard(id);

        existing.setAmount(request.getAmount());
        existing.setOwner(request.getOwner());

        return repository.save(existing);
    }

    public void deleteCashCard(Long id) {

        if (!repository.existsById(id)) {
            throw new CashCardNotFoundException(id);
        }

        repository.deleteById(id);
    }
}