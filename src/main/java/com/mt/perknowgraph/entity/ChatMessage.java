package com.mt.perknowgraph.entity;

import com.mt.perknowgraph.entity.enums.MessageRole;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chat_messages")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessage extends BaseEntity{
    //đoạn chat của AI và user
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, name = "session_id")
    private String sessionId;
    @Enumerated(EnumType.STRING) private MessageRole role;
    @Lob private String content;
    @Column(name = "reference_note_ids")
    private String referencedNoteIds; //(Danh sách ID ghi chú nguồn dạng JSON/CSV)
}
