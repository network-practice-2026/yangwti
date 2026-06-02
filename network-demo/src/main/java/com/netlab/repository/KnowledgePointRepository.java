package com.netlab.repository;

import com.netlab.model.KnowledgePoint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KnowledgePointRepository extends JpaRepository<KnowledgePoint, Long> {

    /** 按层查询（不含关键字过滤） */
    Page<KnowledgePoint> findByLayer(String layer, Pageable pageable);

    /** 模糊搜索：按层 + 关键字（标题或内容匹配） */
    @Query("SELECT k FROM KnowledgePoint k WHERE k.layer = :layer AND " +
           "(LOWER(k.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(k.content) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<KnowledgePoint> findByLayerAndKeyword(@Param("layer") String layer,
                                                @Param("keyword") String keyword,
                                                Pageable pageable);

    /** 按标题模糊搜索（用于知识图谱点击查询） */
    List<KnowledgePoint> findByTitleContainingIgnoreCase(String title);
}
