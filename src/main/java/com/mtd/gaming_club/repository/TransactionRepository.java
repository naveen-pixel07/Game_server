package com.mtd.gaming_club.repository;

import com.mtd.gaming_club.entity.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends MongoRepository<Transaction, String> {
    List<Transaction> findByMemberId(String memberId);
    List<Transaction> findByGameId(String gameId);
    List<Transaction> findByMemberIdOrderByDateDesc(String memberId);
    List<Transaction> findByGameIdOrderByDateDesc(String gameId);
}
