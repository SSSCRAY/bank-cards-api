package com.example.bankcards.entity;

import com.example.bankcards.util.CryptoUtil;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "cards")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_number", nullable = false, unique = true)
    private String cardNumber;

    @Column(name = "encrypted_card_number")  // Добавлено новое поле
    private String encryptedCardNumber;

    @Column(name = "masked_number", nullable = false, length = 19)
    private String maskedNumber; // **** **** **** 1234

    @Column(name = "owner_name", nullable = false, length = 100)
    private String ownerName;

    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiryDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CardStatus status;

    @Column(name = "balance", nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @PrePersist
    @PreUpdate
    public void encryptCardNumber() {
        if (cardNumber != null) {
            encryptedCardNumber = CryptoUtil.encrypt(cardNumber);
            // Маскируем номер для отображения
            maskedNumber = "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
        }
    }

    @PostLoad
    public void decryptCardNumber() {
        if (encryptedCardNumber != null) {
            cardNumber = CryptoUtil.decrypt(encryptedCardNumber);
        }
    }
}