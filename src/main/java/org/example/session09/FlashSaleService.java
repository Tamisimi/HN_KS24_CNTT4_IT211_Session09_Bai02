package org.example.session09;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FlashSaleService {

    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        logger.info("Đang xử lý mã giảm giá: {} cho user: {}", code, userId);

        try {

            logger.info("Áp dụng mã giảm giá {} cho user {} thành công", code, userId);

        } catch (Exception e) {
            logger.error("Lỗi khi áp dụng mã giảm giá {} cho user {}", code, userId, e);
        }
    }
}