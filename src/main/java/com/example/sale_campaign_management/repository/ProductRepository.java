package com.example.sale_campaign_management.repository;

import com.example.sale_campaign_management.model.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Modifying
    @Transactional
    @Query(value = """
UPDATE products p
JOIN (
    SELECT cd.product_id, SUM(cd.discount) AS total_discount
    FROM campaign_discount_info cd
    JOIN campaigns c ON cd.campaign_id = c.campaign_id
    WHERE c.status = 'UPCOMING' AND c.start_date = CURDATE()
    GROUP BY cd.product_id
) d ON p.product_id = d.product_id
SET
    p.discount = d.total_discount,
    p.current_price = p.mrp - (p.mrp * d.total_discount / 100)
""", nativeQuery = true)
    void applyCampaignDiscounts();

    @Modifying
    @Transactional
    @Query(value = """
UPDATE products p
JOIN (
    SELECT cd.product_id, SUM(cd.discount) AS remove_discount
    FROM campaign_discount_info cd
    JOIN campaigns c ON cd.campaign_id = c.campaign_id
    WHERE c.status = 'ACTIVE' AND c.end_date = CURDATE()
    GROUP BY cd.product_id
) d ON p.product_id = d.product_id
SET
    p.discount = p.discount - d.remove_discount,
    p.current_price = p.mrp - (p.mrp * (p.discount - d.remove_discount) / 100)
""", nativeQuery = true)
    void removeCampaignDiscounts();
}
