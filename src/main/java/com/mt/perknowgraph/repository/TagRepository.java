package com.mt.perknowgraph.repository;

import com.mt.perknowgraph.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TagRepository extends JpaRepository<Tag,Long> {
    @Query("SELECT t FROM Tag t WHERE LOWER(t.name) = :name")
    Optional<Tag> findByNameIgnoreCase(@Param("name") String name);
}
