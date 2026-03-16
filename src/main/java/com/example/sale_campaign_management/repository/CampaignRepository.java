package com.example.sale_campaign_management.repository;

import com.example.sale_campaign_management.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Integer> {
    
    @Modifying
    @Query(value = """
    UPDATE campaigns
    SET status = 'ACTIVE'
    WHERE start_date = :today
    AND status = 'UPCOMING'
""", nativeQuery = true)
    void activateCampaigns(@Param("today") LocalDate today);


    @Modifying
    @Query(value = """
    UPDATE campaigns
    SET status = 'EXPIRED'
    WHERE end_date = :today
    AND status = 'ACTIVE'
""", nativeQuery = true)
    void expireCampaigns(@Param("today") LocalDate today);
}
