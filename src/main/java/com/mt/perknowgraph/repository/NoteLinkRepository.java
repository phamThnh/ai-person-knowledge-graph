package com.mt.perknowgraph.repository;

import com.mt.perknowgraph.entity.NoteLink;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteLinkRepository extends JpaRepository<NoteLink,Long> {
    boolean existsBySourceNoteIdAndTargetNoteId(Long sourceId, Long targetId);

    //lấy toàn bộ cạnh cho Cytoscape.js không bị N+1
    @Query("SELECT nl FROM NoteLink nl JOIN FETCH nl.sourceNote JOIN FETCH nl.targetNote")
    List<NoteLink> findAllWithNotes();

    //Dùng cho BFS getSubGraph và getRelatedNotes
    @Query("SELECT nl FROM NoteLink nl JOIN FETCH nl.sourceNote JOIN FETCH nl.targetNote WHERE nl.sourceNote.id = :noteId OR nl.targetNote.id = :noteId")
    List<NoteLink> findByNoteIdWithNotes(@Param("noteId") Long noteId);
}
