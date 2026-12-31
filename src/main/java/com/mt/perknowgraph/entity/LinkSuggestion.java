package com.mt.perknowgraph.entity;

import com.mt.perknowgraph.entity.enums.SuggestionStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "link_suggestions")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class LinkSuggestion extends BaseEntity{
    //liên kết giữa 2 note mà AI đề xuất
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_note_id")
    private Note sourceNote;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_note_id")
    private Note targetNote;
    @Column(name = "similarity_score")
    private Double similarityScore;
    @Lob private String reason;
    @Enumerated(EnumType.STRING)
    private SuggestionStatus status;
}
