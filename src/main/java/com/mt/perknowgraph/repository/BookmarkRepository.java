package com.mt.perknowgraph.repository;

import com.mt.perknowgraph.entity.Bookmark;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
    @Query("SELECT b FROM Bookmark b WHERE b.id = :noteId")
    Page<Bookmark> findByNoteId(@Param("noteId") Long noteId, Pageable pageable);

    //Lấy danh sách Bookmark phân trang kèm tên ghi chú liên kết, note có thể NULL
    @Query(value = "SELECT b FROM Bookmark b LEFT JOIN FETCH b.note",
    countQuery = "SELECT COUNT(b) FROM Bookmark b ")
    Page<Bookmark> findAllWithNote(Pageable pageable);
}
