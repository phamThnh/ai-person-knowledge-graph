package com.mt.perknowgraph.entity;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "note_links")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoteLink extends BaseEntity{ //note này liên kết đến note nào
    //mối quan hệ giữa 2 note
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_note_id", nullable = false)
    private Note sourceNote;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_note_id", nullable = false)
    private Note targetNote;
    @Column(name = "relation_type")
    private String relationType;
    private Double weight;
    @Column(name = "is_ai_generated")
    private Boolean isAiGenerated;
    @Lob private String description;
}
