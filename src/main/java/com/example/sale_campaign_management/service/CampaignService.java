package com.example.sale_campaign_management.service;

import com.example.sale_campaign_management.model.Campaign;
import com.example.sale_campaign_management.repository.CampaignRepository;
import com.example.sale_campaign_management.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CampaignService {
    @Autowired
    CampaignRepository campaignRepository;

    @Autowired
    ProductRepository productRepository;

    public void saveCampaign(Campaign campaign) {
        campaignRepository.save(campaign);
    }

    @Scheduled(cron = "0 48 16 * * ?")
    @Transactional
    public void checkCampaignsStartDateAndApplyDiscounts() {
        LocalDate today = LocalDate.now();
        productRepository.applyCampaignDiscounts();
        campaignRepository.activateCampaigns(today);
    }

    @Scheduled(cron = "0 50 16 * * ?")
    @Transactional
    public void checkCampaignsEndDateAndRemoveDiscounts() {
        LocalDate today = LocalDate.now();
        productRepository.removeCampaignDiscounts();
        campaignRepository.expireCampaigns(today);
    }
}
