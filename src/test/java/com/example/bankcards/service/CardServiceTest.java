package com.example.bankcards.service;

import com.example.bankcards.dto.CardCreateDTO;
import com.example.bankcards.dto.CardResponseDTO;
import com.example.bankcards.entity.CardsEntity;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;


import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
class CardServiceTest {

    @Mock
    private CardRepository cardRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CardService cardService;

    @Test
    void createCard_ShouldSaveCard() {
        UserEntity user = new UserEntity();
        user.setId(1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(cardRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        CardCreateDTO dto = new CardCreateDTO("1234567812345678", "John Doe", LocalDate.now().plusYears(2));

        CardResponseDTO result = cardService.createCard(dto, 1L);

        assertEquals("**** **** **** 5678", result.getMaskedNumber());
        assertEquals(BigDecimal.ZERO, result.getBalance());
    }

    @Test
    void testCardEncryption() {
        CardsEntity card = new CardsEntity();
        card.setCardNumber("1234567890123456"); // Используем SETTER, а не getter
        card.setBalance(BigDecimal.valueOf(1000));


        CardsEntity saved = cardRepository.save(card);

        assertNotNull(saved.getId());
        assertNotNull(saved.getCardNumber());

        assertNotEquals("1234567890123456", saved.getEncryptedCardNumber());

        assertEquals("**** **** **** 3456", saved.getMaskedNumber());
    }
}