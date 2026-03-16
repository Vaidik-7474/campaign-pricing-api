package com.example.sale_campaign_management.controller;

import com.example.sale_campaign_management.model.Campaign;
import com.example.sale_campaign_management.service.CampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("campaigns")
public class CampaignController {
    @Autowired
    CampaignService campaignService;

    @PostMapping("save")
    public void save(@RequestBody Campaign campaign) {
        campaignService.saveCampaign(campaign);
    }
}
