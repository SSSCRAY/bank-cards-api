package com.example.bankcards.dto;

import com.example.bankcards.entity.CardStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CardResponseDTO {
    private Long id;
    private String maskedNumber;
    private String ownerName;
    private LocalDate expiryDate;
    private CardStatus status;
    private BigDecimal balance;

    // Конструктор по умолчанию
    public CardResponseDTO() {}

    // Полный конструктор
    public CardResponseDTO(Long id, String maskedNumber, String ownerName,
                           LocalDate expiryDate, CardStatus status, BigDecimal balance) {
        this.id = id;
        this.maskedNumber = maskedNumber;
        this.ownerName = ownerName;
        this.expiryDate = expiryDate;
        this.status = status;
        this.balance = balance;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMaskedNumber() { return maskedNumber; }
    public void setMaskedNumber(String maskedNumber) { this.maskedNumber = maskedNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public CardStatus getStatus() { return status; }
    public void setStatus(CardStatus status) { this.status = status; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}
