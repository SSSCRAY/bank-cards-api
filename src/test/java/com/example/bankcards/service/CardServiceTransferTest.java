package com.example.bankcards.service;

import com.example.bankcards.dto.TransferRequestDTO;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.CardsEntity;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
class CardServiceTransferTest {

    @Autowired
    private CardService cardService;

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    void testSuccessfulTransfer() {
        // 1. Создаём пользователя
        UserEntity user = new UserEntity();
        user.setUsername("testuser");  // Устанавливаем username
        // user = userRepository.save(user);  // Если нужно сохранить в БД

        // 2. Создаём карты и привязываем пользователя
        CardsEntity card1 = CardsEntity.builder()
                .cardNumber("1111222233334444")
                .maskedNumber("**** **** **** 4444")
                .ownerName("Test User")
                .expiryDate(LocalDate.now().plusYears(2))
                .status(CardStatus.ACTIVE)
                .balance(new BigDecimal("100.00"))
                .user(user)  // ⚠️ Важно: устанавливаем пользователя!
                .build();

        CardsEntity card2 = CardsEntity.builder()
                .cardNumber("5555666677778888")
                .maskedNumber("**** **** **** 8888")
                .ownerName("Test User")
                .expiryDate(LocalDate.now().plusYears(2))
                .status(CardStatus.ACTIVE)
                .balance(new BigDecimal("50.00"))
                .user(user)  // ⚠️ Та же самая привязка
                .build();

        // 3. Сохраняем карты
        card1 = cardRepository.save(card1);
        card2 = cardRepository.save(card2);

        // 4. Создаём запрос на перевод
        TransferRequestDTO req = new TransferRequestDTO(
                card1.getId(),
                card2.getId(),
                new BigDecimal("30.00")
        );

        // 5. Выполняем перевод (передаём username пользователя)
        cardService.transfer(req, user.getUsername());

        // 6. Проверяем результат
        CardsEntity updatedCard1 = cardRepository.findById(card1.getId()).orElseThrow();
        CardsEntity updatedCard2 = cardRepository.findById(card2.getId()).orElseThrow();

        assertEquals(new BigDecimal("70.00"), updatedCard1.getBalance());
        assertEquals(new BigDecimal("80.00"), updatedCard2.getBalance());
        assertFalse(transactionRepository.findAll().isEmpty());
    }
}
