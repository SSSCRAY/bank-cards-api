package com.example.bankcards.dto;

import com.example.bankcards.entity.CardsEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class TransactionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "from_card_id", nullable = false)
    private CardsEntity fromCard;

    @ManyToOne
    @JoinColumn(name = "to_card_id", nullable = false)
    private CardsEntity toCard;

    private BigDecimal amount;

    private LocalDateTime createdAt = LocalDateTime.now();

    public TransactionEntity(CardsEntity fromCard, CardsEntity toCard, BigDecimal amount, LocalDateTime createdAt) {
        this.fromCard = fromCard;
        this.toCard = toCard;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public TransactionEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CardsEntity getFromCard() {
        return fromCard;
    }

    public void setFromCard(CardsEntity fromCard) {
        this.fromCard = fromCard;
    }

    public CardsEntity getToCard() {
        return toCard;
    }

    public void setToCard(CardsEntity toCard) {
        this.toCard = toCard;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}