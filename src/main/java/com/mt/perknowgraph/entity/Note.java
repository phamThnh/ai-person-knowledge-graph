package com.mt.perknowgraph.entity;

import com.mt.perknowgraph.entity.enums.NoteSourceType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "notes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Note extends BaseEntity{
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private
    String title;
    @Lob private String contentHtml; //(HTML từ GrapesJS)
    @Lob private String plainText; //(Văn bản thuần cho AI)
    private String topic;
    @Lob
    private String summary;
    @Enumerated(EnumType.STRING)
    private NoteSourceType sourceType;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "note_tags",
            joinColumns = @JoinColumn(name = "note_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<Tag> tags = new HashSet<>();
}
