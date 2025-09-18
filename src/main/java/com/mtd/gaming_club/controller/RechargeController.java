package com.mtd.gaming_club.controller;

import com.mtd.gaming_club.dto.RechargeDto;
import com.mtd.gaming_club.entity.Recharge;
import com.mtd.gaming_club.service.RechargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/recharges")
@CrossOrigin(origins = "*")
public class RechargeController {
    
    @Autowired
    private RechargeService rechargeService;
    
    @GetMapping
    public ResponseEntity<List<Recharge>> getAllRecharges() {
        List<Recharge> recharges = rechargeService.getAllRecharges();
        return ResponseEntity.ok(recharges);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Recharge> getRechargeById(@PathVariable String id) {
        Optional<Recharge> recharge = rechargeService.getRechargeById(id);
        return recharge.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<Recharge>> getRechargesByMemberId(@PathVariable String memberId) {
        List<Recharge> recharges = rechargeService.getRechargesByMemberId(memberId);
        return ResponseEntity.ok(recharges);
    }
    
    @PostMapping
    public ResponseEntity<Recharge> createRecharge(@Valid @RequestBody RechargeDto rechargeDto) {
        try {
            Recharge recharge = new Recharge(rechargeDto.getMemberId(), rechargeDto.getAmount());
            Recharge createdRecharge = rechargeService.createRecharge(recharge);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdRecharge);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecharge(@PathVariable String id) {
        try {
            rechargeService.deleteRecharge(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
