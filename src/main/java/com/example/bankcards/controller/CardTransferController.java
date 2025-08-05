package com.example.bankcards.controller;

import com.example.bankcards.dto.TransferRequestDTO;
import com.example.bankcards.service.CardService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/cards")

public class CardTransferController {

    private final CardService cardService;

    public CardTransferController(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferRequestDTO request, Principal principal) {
        cardService.transfer(request, principal.getName());
        return ResponseEntity.ok("Transfer successful");
    }
}