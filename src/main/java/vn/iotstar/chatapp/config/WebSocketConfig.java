package vn.iotstar.chatapp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    /**
     * Đăng ký Endpoint (Điểm kết nối)
     * Đây là nơi Client (Frontend) sẽ gọi đến đầu tiên để bắt tay (Handshake) với Server.
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws") // Đường dẫn kết nối là http://localhost:8080/ws
                .setAllowedOriginPatterns("*") // Cho phép kết nối từ mọi nguồn (tránh lỗi CORS)
                .withSockJS(); // Kích hoạt SockJS để hỗ trợ trình duyệt cũ không có WebSocket
    }

    /**
     * Cấu hình Message Broker (Bộ điều phối tin nhắn)
     * Quyết định tin nhắn đi đâu, về đâu.
     */
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // 1. Prefix cho các tin nhắn từ Client --> Server
        // Ví dụ: Client gửi tới "/app/chat.sendMessage"
        registry.setApplicationDestinationPrefixes("/app");

        // 2. Prefix cho các tin nhắn từ Server --> Client (Subscribe)
        // "/topic": Thường dùng cho thông báo chung (Public Chat)
        // "/queue": Thường dùng cho tin nhắn riêng tư (1-1 Support)
        registry.enableSimpleBroker("/topic", "/queue");
    }
}