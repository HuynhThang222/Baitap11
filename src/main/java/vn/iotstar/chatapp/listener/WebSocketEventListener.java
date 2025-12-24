package vn.iotstar.chatapp.listener;

import vn.iotstar.chatapp.model.ChatMessage;
import vn.iotstar.chatapp.model.MessageType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.util.Objects;

@Component
@Slf4j
@RequiredArgsConstructor
public class WebSocketEventListener {

    private final SimpMessageSendingOperations messagingTemplate;

    /**
     * Lắng nghe sự kiện mất kết nối (Disconnect)
     */
    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
        
        // Lấy tên người dùng từ session (đã lưu ở ChatController lúc addUser)
        String username = (String) headerAccessor.getSessionAttributes().get("username");

        if (username != null) {
            log.info("Người dùng ngắt kết nối: {}", username);

            // Tạo tin nhắn thông báo rời phòng
            var chatMessage = ChatMessage.builder()
                    .type(MessageType.LEAVE)
                    .sender(username)
                    .build();

            // Gửi tin nhắn này cho tất cả client đang subscribe '/topic/public'
            messagingTemplate.convertAndSend("/topic/public", chatMessage);
        }
    }
}