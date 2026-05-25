package re.bt1.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FlashSaleService {

    private static final Logger log = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        // Log thông tin đầu vào ở mức INFO
        log.info("Đang xử lý mã giảm giá: {} cho user: {}", code, userId);

        try {
            // ... business logic áp dụng mã giảm giá
            // Ví dụ:
            // discountService.apply(userId, code);

            log.info("Áp dụng mã giảm giá thành công cho user: {}, code: {}", userId, code);
        } catch (Exception e) {
            // Log lỗi đầy đủ với stack trace
            log.error("Lỗi khi áp dụng mã giảm giá cho user: {}, code: {}. Message: {}",
                    userId, code, e.getMessage(), e);
            // Tùy nghiệp vụ: có thể ném lại exception để tầng trên xử lý
            // throw e;
        }
    }
}

