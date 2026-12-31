package com.mt.perknowgraph.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "note_entity_mappings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NoteEntityMapping extends BaseEntity{
    //đối tượng trung gian giữa Note và KnowledgeEntity
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "note_id", nullable = false)
    private Note note;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entity_id", nullable = false)
    private KnowledgeEntity entity;
    private Double confidence;
    @Column(name = "mention_count")
    private Integer mentionCount;
}
