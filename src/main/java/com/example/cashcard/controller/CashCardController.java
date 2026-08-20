package com.example.cashcard.controller;

import com.example.cashcard.dto.CashCardRequest;
import com.example.cashcard.entity.CashCard;
import com.example.cashcard.service.CashCardService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/cashcards")
public class CashCardController {

    private final CashCardService service;

    public CashCardController(
            CashCardService service) {

        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CashCard>> getAll() {

        return ResponseEntity.ok(
                service.getAllCashCards()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CashCard> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getCashCard(id)
        );
    }

    @PostMapping
    public ResponseEntity<CashCard> create(
            @Valid
            @RequestBody CashCardRequest request) {

        CashCard created =
                service.createCashCard(request);

        URI location =
                URI.create(
                    "/cashcards/" + created.getId()
                );

        return ResponseEntity
                .created(location)
                .body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CashCard> update(
            @PathVariable Long id,
            @Valid
            @RequestBody CashCardRequest request) {

        CashCard updated =
                service.updateCashCard(id, request);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        service.deleteCashCard(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}