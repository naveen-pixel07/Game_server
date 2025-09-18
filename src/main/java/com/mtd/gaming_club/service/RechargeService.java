package com.mtd.gaming_club.service;

import com.mtd.gaming_club.entity.Recharge;
import com.mtd.gaming_club.entity.Member;
import com.mtd.gaming_club.repository.RechargeRepository;
import com.mtd.gaming_club.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RechargeService {
    
    @Autowired
    private RechargeRepository rechargeRepository;
    
    @Autowired
    private MemberRepository memberRepository;
    
    public List<Recharge> getAllRecharges() {
        return rechargeRepository.findAll();
    }
    
    public Optional<Recharge> getRechargeById(String id) {
        return rechargeRepository.findById(id);
    }
    
    public List<Recharge> getRechargesByMemberId(String memberId) {
        return rechargeRepository.findByMemberIdOrderByDateDesc(memberId);
    }
    
    public Recharge createRecharge(Recharge recharge) {
        // Verify member exists
        Member member = memberRepository.findById(recharge.getMemberId())
            .orElseThrow(() -> new RuntimeException("Member not found with id: " + recharge.getMemberId()));
        
        // Update member's balance
        Double newBalance = member.getBalance() + recharge.getAmount();
        if (newBalance > 10000) {
            throw new RuntimeException("Recharge would exceed maximum balance limit of 10000");
        }
        
        member.setBalance(newBalance);
        memberRepository.save(member);
        
        return rechargeRepository.save(recharge);
    }
    
    public void deleteRecharge(String id) {
        Recharge recharge = rechargeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Recharge not found with id: " + id));
        
        // Deduct amount from member's balance
        Member member = memberRepository.findById(recharge.getMemberId())
            .orElseThrow(() -> new RuntimeException("Member not found with id: " + recharge.getMemberId()));
        
        Double newBalance = member.getBalance() - recharge.getAmount();
        if (newBalance < 0) {
            throw new RuntimeException("Cannot delete recharge: would result in negative balance");
        }
        
        member.setBalance(newBalance);
        memberRepository.save(member);
        
        rechargeRepository.deleteById(id);
    }
}
