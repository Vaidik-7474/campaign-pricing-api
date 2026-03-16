package com.example.sale_campaign_management.service;

import com.example.sale_campaign_management.DTO.PageResponse;
import com.example.sale_campaign_management.model.Product;
import com.example.sale_campaign_management.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public void addProducts(List<Product> products) {
        productRepository.saveAll(products);
    }

    public PageResponse getProducts(Pageable pageable) {
        Page<Product> res = productRepository.findAll(pageable);
        return new PageResponse(res.getContent(), res.getNumber(), res.getSize(), res.getTotalPages(), res.getTotalElements(), HttpStatus.OK, "products fetched successfully");
    }

//    public void applyDiscount() {
//        for (Campaign campaign : campaigns) {
//            List<CampaignDiscount> campaignDiscountProducts = campaignDiscountRepository.findAllByCampaignId(campaign.getId());
//
//            List<Product> updated = new ArrayList<>();
//
//            for (CampaignDiscount cd : campaignDiscountProducts) {
//                Product product = productRepository.findById(cd.getProductId()).orElseThrow();
//
//                int newDiscount = product.getDiscount() + cd.getDiscount();
//                product.setDiscount(newDiscount);
//
//                BigDecimal discountAmount = product.getMrp()
//                        .multiply(BigDecimal.valueOf(newDiscount))
//                        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//
//                BigDecimal newPrice = product.getMrp().subtract(discountAmount);
//                product.setCurrentPrice(newPrice);
//
//                updated.add(product);
//            }
//
//            productRepository.saveAll(updated);
//        }
//    }

//    public void removeDiscount(List<Campaign> campaigns) {
//        List<Integer> campaignIds = campaigns.stream()
//                .map(Campaign::getId)
//                .toList();
//
//        productRepository.removeDiscount(campaignIds);
//
//        for (Campaign campaign : campaigns) {
//            List<CampaignDiscount> campaignDiscountProducts = campaignDiscountRepository.findAllByCampaignId(campaign.getId());
//
//            List<Product> updated = new ArrayList<>();
//
//            for (CampaignDiscount cd : campaignDiscountProducts) {
//                Product product = productRepository.findById(cd.getProductId()).orElseThrow();
//
//                int newDiscount = product.getDiscount() - cd.getDiscount();
//                product.setDiscount(newDiscount);
//
//                BigDecimal discountAmount = product.getMrp()
//                        .multiply(BigDecimal.valueOf(newDiscount))
//                        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//
//                BigDecimal newPrice = product.getMrp().subtract(discountAmount);
//
//                product.setCurrentPrice(newPrice);
//
//                updated.add(product);
//            }
//
//            productRepository.saveAll(updated);
//        }
//    }
}
