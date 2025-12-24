package vn.iotstar.chatapp.repository;

import vn.iotstar.chatapp.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    // JpaRepository đã có sẵn các hàm save(), findAll(), delete()...
    // Bạn không cần viết thêm gì trừ khi muốn tìm kiếm đặc biệt.
}