package vn.iotstar.chatapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Table(name = "chat_messages") // Tên bảng trong Database
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Khóa chính (Tự tăng)

    @Column(nullable = false)
    private String content; // Nội dung tin nhắn

    @Column(nullable = false)
    private String sender;  // Tên người gửi

    @Enumerated(EnumType.STRING)
    private MessageType type; // Loại tin nhắn (Lưu dưới dạng chuỗi "CHAT", "JOIN"...)

    private Date timestamp;   // Thời gian gửi tin
}