package com.mtd.gaming_club.service;

import com.mtd.gaming_club.entity.Member;
import com.mtd.gaming_club.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
    
    @Autowired
    private MemberRepository memberRepository;
    
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
    
    public Optional<Member> getMemberById(String id) {
        return memberRepository.findById(id);
    }
    
    public Optional<Member> getMemberByPhone(String phone) {
        return memberRepository.findByPhone(phone);
    }
    
    public Member createMember(Member member) {
        if (memberRepository.existsByPhone(member.getPhone())) {
            throw new RuntimeException("Member with phone number " + member.getPhone() + " already exists");
        }
        return memberRepository.save(member);
    }
    
    public Member updateMember(String id, Member memberDetails) {
        Member member = memberRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
        
        // Check if phone number is being changed and if it already exists
        if (!member.getPhone().equals(memberDetails.getPhone()) && 
            memberRepository.existsByPhone(memberDetails.getPhone())) {
            throw new RuntimeException("Member with phone number " + memberDetails.getPhone() + " already exists");
        }
        
        member.setName(memberDetails.getName());
        member.setPhone(memberDetails.getPhone());
        member.setBalance(memberDetails.getBalance());
        
        return memberRepository.save(member);
    }
    
    public void deleteMember(String id) {
        if (!memberRepository.existsById(id)) {
            throw new RuntimeException("Member not found with id: " + id);
        }
        memberRepository.deleteById(id);
    }
    
    public Member updateBalance(String id, Double newBalance) {
        Member member = memberRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
        
        member.setBalance(newBalance);
        return memberRepository.save(member);
    }
}
