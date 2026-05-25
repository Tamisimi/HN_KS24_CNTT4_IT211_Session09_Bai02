package org.example.session09;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public void applyDiscountCode(String userId, String code) {

        try {
            if (code.equals("VIP")) {
                logger.info("Áp dụng mã giảm giá VIP thành công cho user: {}", userId);

            } else if (code.equals("EXPIRED")) {
                logger.warn("Mã giảm giá đã hết hạn: {} - User: {}", code, userId);

            } else {
                logger.error("Lỗi hệ thống khi kiểm tra mã giảm giá: {} - User: {}", code, userId);
            }
        } catch (Exception e) {
            logger.error("Lỗi bất ngờ khi xử lý mã giảm giá cho user: {}", userId, e);
        }
    }
}