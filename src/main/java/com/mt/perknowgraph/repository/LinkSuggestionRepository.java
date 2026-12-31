package com.mt.perknowgraph.repository;

import com.mt.perknowgraph.entity.LinkSuggestion;
import com.mt.perknowgraph.entity.enums.SuggestionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LinkSuggestionRepository extends JpaRepository<LinkSuggestion,Long> {
    //Lấy danh sách đề xuất liên kết phân trang kèm tiêu đề 2 ghi chú
    @Query(value = "SELECT ls FROM LinkSuggestion ls LEFT JOIN FETCH ls.sourceNote LEFT JOIN FETCH ls.targetNote WHERE ls.status = :status",
    countQuery = "SELECT COUNT(ls) FROM LinkSuggestion ls WHERE ls.status = :status")
    Page<LinkSuggestion> findByStatusWithNotes(@Param("status") SuggestionStatus status, Pageable pageable);
}
