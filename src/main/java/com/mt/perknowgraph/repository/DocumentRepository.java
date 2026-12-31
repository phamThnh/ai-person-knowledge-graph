package com.mt.perknowgraph.repository;

import com.mt.perknowgraph.entity.Document;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<Document,Long> {
    @Query("SELECT d FROM Document d WHERE d.id = : noteId")
    Page<Document> findByNoteId(@Param("noteId") Long noteId, Pageable pageable);
}
