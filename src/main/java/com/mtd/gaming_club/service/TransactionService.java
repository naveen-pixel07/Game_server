package com.mtd.gaming_club.service;

import com.mtd.gaming_club.entity.Transaction;
import com.mtd.gaming_club.entity.Member;
import com.mtd.gaming_club.entity.Game;
import com.mtd.gaming_club.repository.TransactionRepository;
import com.mtd.gaming_club.repository.MemberRepository;
import com.mtd.gaming_club.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Autowired
    private GameRepository gameRepository;
    
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
    
    public Optional<Transaction> getTransactionById(String id) {
        return transactionRepository.findById(id);
    }
    
    public List<Transaction> getTransactionsByMemberId(String memberId) {
        return transactionRepository.findByMemberIdOrderByDateDesc(memberId);
    }
    
    public List<Transaction> getTransactionsByGameId(String gameId) {
        return transactionRepository.findByGameIdOrderByDateDesc(gameId);
    }
    
    public Transaction createTransaction(Transaction transaction) {
        // Verify member exists
        Member member = memberRepository.findById(transaction.getMemberId())
            .orElseThrow(() -> new RuntimeException("Member not found with id: " + transaction.getMemberId()));
        
        // Verify game exists
        Game game = gameRepository.findById(transaction.getGameId())
            .orElseThrow(() -> new RuntimeException("Game not found with id: " + transaction.getGameId()));
        
        // Check if game is active
        if (game.getStatus() != com.mtd.gaming_club.enums.GameStatus.ACTIVE) {
            throw new RuntimeException("Game is not currently active");
        }
        
        // Check if member has sufficient balance
        if (member.getBalance() < transaction.getAmount()) {
            throw new RuntimeException("Insufficient balance. Required: " + transaction.getAmount() + ", Available: " + member.getBalance());
        }
        
        // Deduct amount from member's balance
        Double newBalance = member.getBalance() - transaction.getAmount();
        member.setBalance(newBalance);
        memberRepository.save(member);
        
        return transactionRepository.save(transaction);
    }
    
    public void deleteTransaction(String id) {
        Transaction transaction = transactionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
        
        // Refund amount to member's balance
        Member member = memberRepository.findById(transaction.getMemberId())
            .orElseThrow(() -> new RuntimeException("Member not found with id: " + transaction.getMemberId()));
        
        Double newBalance = member.getBalance() + transaction.getAmount();
        if (newBalance > 10000) {
            throw new RuntimeException("Refund would exceed maximum balance limit of 10000");
        }
        
        member.setBalance(newBalance);
        memberRepository.save(member);
        
        transactionRepository.deleteById(id);
    }
}
