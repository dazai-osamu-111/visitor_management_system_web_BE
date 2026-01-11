package com.example.advice_letter_BE.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                // 1. Dùng allowedOriginPatterns để chấp nhận mọi IP trong mạng LAN (192.168...)
                // Kèm theo allowCredentials(true)
                .allowedOriginPatterns("*")

                // 2. QUAN TRỌNG: Phải thêm "OPTIONS" để trình duyệt thực hiện Pre-flight check
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")

                // 3. Cho phép tất cả các Header (như Authorization, Content-Type...)
                .allowedHeaders("*")

                // 4. Cho phép gửi Cookie/Credential (cần thiết cho WebSocket handshake)
                .allowCredentials(true)

                // 5. Cache cấu hình này 1 giờ để đỡ phải hỏi lại nhiều lần
                .maxAge(3600);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Cấu hình để truy cập file ảnh/ghi âm đã upload
        // Ví dụ: http://192.168.1.10:8080/uploads/ten_file.jpg
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
    }
}