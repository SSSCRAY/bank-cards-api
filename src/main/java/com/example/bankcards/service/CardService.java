package com.example.bankcards.service;

import com.example.bankcards.dto.CardCreateDTO;
import com.example.bankcards.dto.CardResponseDTO;
import com.example.bankcards.dto.TransactionEntity;
import com.example.bankcards.dto.TransferRequestDTO;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.CardsEntity;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.TransactionRepository;
import com.example.bankcards.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Pageable;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CardService {

    private final CardRepository cardRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public CardService(CardRepository cardRepository, UserRepository userRepository, TransactionRepository transactionRepository) {
        this.cardRepository = cardRepository;
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }

    public List<CardResponseDTO> getAllCards() {
        return cardRepository.findAll()
                .stream()
                .map(card -> new CardResponseDTO(
                        card.getId(),
                        card.getMaskedNumber(),
                        card.getOwnerName(),
                        card.getExpiryDate(),
                        card.getStatus(),
                        card.getBalance()
                ))
                .collect(Collectors.toList());
    }


    @Transactional
    public CardResponseDTO createCard(CardCreateDTO dto, Long userId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String maskedNumber = "**** **** **** " + dto.getCardNumber().substring(dto.getCardNumber().length() - 4);

        CardsEntity card = CardsEntity.builder()
                .cardNumber(dto.getCardNumber())
                .maskedNumber(maskedNumber)
                .ownerName(dto.getOwnerName())
                .expiryDate(dto.getExpiryDate())
                .status(CardStatus.ACTIVE)
                .balance(BigDecimal.ZERO)
                .user(user)
                .build();

        CardsEntity saved = cardRepository.save(card);

        return new CardResponseDTO(
                saved.getId(),
                saved.getMaskedNumber(),
                saved.getOwnerName(),
                saved.getExpiryDate(),
                saved.getStatus(),
                saved.getBalance()
        );
    }

    public List<CardResponseDTO> getUserCard(Long userId) {
        return cardRepository.findByUserId(userId)
                .stream()
                .map(card -> new CardResponseDTO(
                        card.getId(),
                        card.getMaskedNumber(),
                        card.getOwnerName(),
                        card.getExpiryDate(),
                        card.getStatus(),
                        card.getBalance()
                ))
                .collect(Collectors.toList());
    }

    @Transactional
    public void blockCard(Long cardId) {
        CardsEntity card = cardRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Card not found"));
        card.setStatus(CardStatus.BLOCKED);
        cardRepository.save(card);
    }

    @Transactional
    public void deleteCard(Long cardId) {
        cardRepository.deleteById(cardId);
    }

    @Transactional
    public void activateCard(Long cardId) {
        CardsEntity card = cardRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Card not found"));
        card.setStatus(CardStatus.ACTIVE);
        cardRepository.save(card);
    }

    @Transactional
    public void transfer(TransferRequestDTO req, String username) {
        CardsEntity fromCard = cardRepository.findById(req.fromCardId())
                .orElseThrow(() -> new RuntimeException("Card not found"));

        CardsEntity toCard = cardRepository.findById(req.toCardId())
                .orElseThrow(() -> new RuntimeException("Card not found"));

        // 1. Проверка прав
        if (!fromCard.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Access denied");
        }

        // 2. Проверка баланса
        if (fromCard.getBalance().compareTo(req.amount()) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        // 3. Обновление балансов
        fromCard.setBalance(fromCard.getBalance().subtract(req.amount()));
        toCard.setBalance(toCard.getBalance().add(req.amount()));

        // 4. Сохранение изменений
        cardRepository.save(fromCard);
        cardRepository.save(toCard);

        // 5. Логирование транзакции
        TransactionEntity transaction = new TransactionEntity();
        transaction.setFromCard(fromCard);
        transaction.setToCard(toCard);
        transaction.setAmount(req.amount());

        transactionRepository.save(transaction);
    }

    public Page<CardsEntity> getCards(String status, String owner, Pageable pageable, boolean isAdmin) {
        if (status != null && owner != null && isAdmin) {
            return cardRepository.findByStatusAndOwnerUsername(status, owner, pageable);
        } else if (status != null) {
            return cardRepository.findByStatus(status, pageable);
        } else if (owner != null && isAdmin) {
            return cardRepository.findByOwnerUsername(owner, pageable);
        } else {
            return cardRepository.findAll(pageable);
        }
    }

    public CardsEntity getCardById(Long cardId, String username, boolean isAdmin) {
        CardsEntity card = cardRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Карта не найдена"));

        if (!isAdmin && !card.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Доступ запрещен");
        }

        return card;
    }
}
