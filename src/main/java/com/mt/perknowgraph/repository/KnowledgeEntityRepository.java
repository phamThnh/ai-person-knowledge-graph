package com.mt.perknowgraph.repository;

import com.mt.perknowgraph.entity.KnowledgeEntity;
import com.mt.perknowgraph.entity.enums.EntityType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface KnowledgeEntityRepository extends JpaRepository<KnowledgeEntity,Long> {
    Optional<KnowledgeEntity> findByNameIgnoreCaseAndEntityType(String name, EntityType type);
}
