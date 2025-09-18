package com.mtd.gaming_club.repository;

import com.mtd.gaming_club.entity.Recharge;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RechargeRepository extends MongoRepository<Recharge, String> {
    List<Recharge> findByMemberId(String memberId);
    List<Recharge> findByMemberIdOrderByDateDesc(String memberId);
}
