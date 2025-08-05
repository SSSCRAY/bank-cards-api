package com.example.bankcards.controller;

import com.example.bankcards.dto.CardCreateDTO;
import com.example.bankcards.dto.CardResponseDTO;
import com.example.bankcards.entity.CardsEntity;
import com.example.bankcards.service.CardService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<CardResponseDTO> getAllCards() {
        return cardService.getAllCards();
    }

    // USER: получить свои карты
    @GetMapping("/my")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public List<CardResponseDTO> getMyCards(@RequestParam Long userId) {
        return cardService.getUserCard(userId);
    }

    // ADMIN: создать карту пользователю
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public CardResponseDTO createCard(@RequestBody CardCreateDTO dto, @RequestParam Long userId) {
        return cardService.createCard(dto, userId);
    }

    // ADMIN: заблокировать карту
    @PostMapping("/{id}/block")
    @PreAuthorize("hasRole('ADMIN')")
    public void blockCard(@PathVariable Long id) {
        cardService.blockCard(id);
    }

    // ADMIN: удалить карту
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteCard(@PathVariable Long id) {
        cardService.deleteCard(id);
    }

    @PostMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    public void activateCard(@PathVariable Long id) {
        cardService.activateCard(id);
    }

    @GetMapping
    public Page<CardsEntity> getCards(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String owner,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Principal principal
    ) {
        boolean isAdmin = principal.getName().equals("admin"); // Пример
        Pageable pageable = PageRequest.of(page, size);
        return cardService.getCards(status, owner, pageable, isAdmin);
    }
}
