package com.mt.perknowgraph.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "note_embeddings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NoteEmbedding extends BaseEntity{
    //vector của note
    //chia note thành nhiều chunk để chuyển thành vector
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "note_id", unique = true)
    private Note note;
    @Lob
    @Column(name = "vector_json")
    private String vectorJson;
    @Column(name = "model_name")
    private String modelName;

    private Integer dimensions;
}
