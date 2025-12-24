package vn.iotstar.chatapp.controller;

import vn.iotstar.chatapp.model.ChatMessage;
import vn.iotstar.chatapp.repository.ChatMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Date;
import java.util.List;

@Controller
public class ChatController {

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    /* ------------------------------
       PHẦN 1: WEBSOCKET (Xử lý Chat Real-time)
       ------------------------------ */

    // Nhận tin nhắn từ Client gửi lên, lưu vào DB rồi phát tán ra
    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public ChatMessage sendMessage(@Payload ChatMessage chatMessage) {
        // Gán thời gian hiện tại cho tin nhắn
        chatMessage.setTimestamp(new Date());
        
        // Lưu tin nhắn vào Database (MySQL)
        return chatMessageRepository.save(chatMessage);
    }

    // Xử lý khi có người mới tham gia (Add user vào session)
    @MessageMapping("/chat.addUser")
    @SendTo("/topic/public")
    public ChatMessage addUser(@Payload ChatMessage chatMessage, 
                               SimpMessageHeaderAccessor headerAccessor) {
        // Thêm username vào session của WebSocket để dùng lúc Disconnect
        headerAccessor.getSessionAttributes().put("username", chatMessage.getSender());
        return chatMessage;
    }

    /* ------------------------------
       PHẦN 2: REST API (Hỗ trợ Frontend)
       ------------------------------ */

    // API trả về lịch sử chat (JSON) để Frontend load lại khi F5
    // URL: http://localhost:8080/api/chat/history
    @GetMapping("/api/chat/history")
    @ResponseBody
    public List<ChatMessage> getChatHistory() {
        return chatMessageRepository.findAll();
    }
}