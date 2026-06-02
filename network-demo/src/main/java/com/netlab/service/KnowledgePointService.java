package com.netlab.service;

import com.netlab.model.KnowledgePoint;
import com.netlab.repository.KnowledgePointRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class KnowledgePointService {

    private final KnowledgePointRepository repository;

    public KnowledgePointService(KnowledgePointRepository repository) {
        this.repository = repository;
    }

    /** 分页查询：按层过滤 + 关键字模糊搜索（标题/内容） */
    public Page<KnowledgePoint> getPage(String layer, String keyword, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        if (keyword == null || keyword.trim().isEmpty()) {
            return repository.findByLayer(layer, pageable);
        }
        return repository.findByLayerAndKeyword(layer, keyword.trim(), pageable);
    }

    /** 新增知识点 */
    public KnowledgePoint add(KnowledgePoint kp) {
        return repository.save(kp);
    }

    /** 更新知识点 */
    public KnowledgePoint update(Long id, KnowledgePoint updated) {
        KnowledgePoint kp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("知识点不存在: id=" + id));
        kp.setLayer(updated.getLayer());
        kp.setTitle(updated.getTitle());
        kp.setContent(updated.getContent());
        kp.setCategory(updated.getCategory());
        return repository.save(kp);
    }

    /** 删除知识点 */
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("知识点不存在: id=" + id);
        }
        repository.deleteById(id);
    }

    /** 按标题模糊搜索第一条（用于知识图谱点击查询） */
    public KnowledgePoint searchByKeyword(String keyword) {
        var list = repository.findByTitleContainingIgnoreCase(keyword);
        return list.isEmpty() ? null : list.get(0);
    }
}
