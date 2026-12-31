package com.mt.perknowgraph.repository;

import com.mt.perknowgraph.entity.Note;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface NoteRepository extends JpaRepository<Note,Long> {
    @Query("""
    SELECT n FROM Note n 
    WHERE LOWER(n.title) LIKE LOWER(CONCAT('%', :title, '%'))
    OR LOWER(CAST(n.plainText AS String)) LIKE LOWER(CONCAT('%', :text, '%'))
    """)
    Page<Note> findByTitleContainingIgnoreCaseOrPlainTextContainingIgnoreCase(@Param("title") String title,@Param("text") String text, Pageable pageable);

    @Query("""
    SELECT n FROM Note n WHERE
        n.topic = :topic
        """)
    Page<Note> findByTopic(@Param("topic") String topic, Pageable pageable);

    //Lấy chi tiết ghi chú kèm thẻ trong 1 query).
    @Query("SELECT n FROM Note n LEFT JOIN FETCH n.tags WHERE n.id = :id")
    Optional<Note> findByIdWithTags(@Param("id") Long id);

    //(Dùng cho Knowledge Graph dựng toàn bộ Node & Tag).
    @Query("SELECT DISTINCT n FROM Note n LEFT JOIN FETCH n.tags")
    List<Note> findAllWithTags();
}
