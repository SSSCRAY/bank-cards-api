package com.example.bankcards.repository;

import com.example.bankcards.entity.CardsEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface CardRepository extends JpaRepository<CardsEntity, Long> {
    List<CardsEntity> findByUserId(Long user);

    Page<CardsEntity> findAll(Pageable pageable);

    // Фильтр по статусу
    Page<CardsEntity> findByStatus(String status, Pageable pageable);

    // Фильтр по владельцу
    Page<CardsEntity> findByOwnerUsername(String username, Pageable pageable);

    // Фильтр по статусу и владельцу
    Page<CardsEntity> findByStatusAndOwnerUsername(String status, String username, Pageable pageable);


}
