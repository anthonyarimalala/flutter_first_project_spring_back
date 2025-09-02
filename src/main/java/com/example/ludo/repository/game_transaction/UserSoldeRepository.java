package com.example.ludo.repository.game_transaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ludo.entity.game_transaction.UserSolde;

public interface UserSoldeRepository extends JpaRepository<UserSolde, Long>{
    UserSolde findByUserId(Long userId);

    @Query("SELECT u.solde FROM UserSolde u WHERE u.user.id = :userId")
    Double findSoldeByUserId(@Param("userId") Long userId);
}
