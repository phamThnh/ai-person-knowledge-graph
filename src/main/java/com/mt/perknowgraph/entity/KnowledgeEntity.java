package com.mt.perknowgraph.entity;

import com.mt.perknowgraph.entity.enums.EntityType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "knowledge_entities")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeEntity extends BaseEntity{
    //Thực thể kiến thức riêng biệt
    //một ghi chú có thể liên quan đến nhiều kiến thức
    //môt kiến thức có thể liên quan đến nhiều chi thức
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Enumerated(EnumType.STRING)
    private EntityType entityType;
    private String description;
}
