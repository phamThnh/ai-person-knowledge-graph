package com.mt.perknowgraph.repository;

import com.mt.perknowgraph.entity.NoteEntityMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteEntityMappingRepository extends JpaRepository<NoteEntityMapping,Long> {

    //Lấy danh sách thực thể của 1 ghi chú
    @Query("SELECT m FROM NoteEntityMapping m JOIN FETCH m.entity WHERE m.note.id = :noteId")
    List<NoteEntityMapping> findByNoteIdWithEntity(@Param("noteId") Long noteId);

    //Dùng khi dựng Knowledge Graph có node thực thể
    @Query("SELECT m FROM NoteEntityMapping m JOIN FETCH m.note JOIN FETCH m.entity")
    List<NoteEntityMapping> findAllWithNoteAndEntity();
}
