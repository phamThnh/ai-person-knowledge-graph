package com.mt.perknowgraph.repository;

import com.mt.perknowgraph.entity.NoteEmbedding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface NoteEmbeddingRepository extends JpaRepository<NoteEmbedding,Long> {
    @Query("SELECT ne FROM NoteEmbedding ne WHERE ne.id = :noteId")
    Optional<NoteEmbedding> findByNoteId(@Param("noteId") Long noteId);

    //Lấy toàn bộ vector kèm thông tin Note cho Semantic Search và Similar Notes
    @Query("SELECT ne FROM NoteEmbedding ne JOIN FETCH ne.note")
    List<NoteEmbedding> findAllWithNote();
}
