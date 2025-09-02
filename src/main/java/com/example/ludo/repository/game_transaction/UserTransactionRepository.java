package com.example.ludo.repository.game_transaction;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ludo.entity.game_transaction.UserTransaction;

public interface UserTransactionRepository extends JpaRepository<UserTransaction, Long>{

}
