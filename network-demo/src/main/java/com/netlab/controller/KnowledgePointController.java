package com.netlab.controller;

import com.netlab.model.KnowledgePoint;
import com.netlab.service.KnowledgePointService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/knowledge")
public class KnowledgePointController {

    private final KnowledgePointService service;

    public KnowledgePointController(KnowledgePointService service) {
        this.service = service;
    }

    /** GET /api/knowledge/list?layer=&page=0&size=5&keyword= */
    @GetMapping("/list")
    public ResponseEntity<Page<KnowledgePoint>> list(
            @RequestParam(defaultValue = "application") String layer,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(service.getPage(layer, keyword, page, size));
    }

    /** POST /api/knowledge/add  JSON body */
    @PostMapping("/add")
    public ResponseEntity<KnowledgePoint> add(@RequestBody KnowledgePoint kp) {
        return ResponseEntity.ok(service.add(kp));
    }

    /** PUT /api/knowledge/update/{id}  JSON body */
    @PutMapping("/update/{id}")
    public ResponseEntity<KnowledgePoint> update(@PathVariable Long id,
                                                  @RequestBody KnowledgePoint kp) {
        return ResponseEntity.ok(service.update(id, kp));
    }

    /** DELETE /api/knowledge/delete/{id} */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(Map.of("status", "ok"));
    }

    /** GET /api/knowledge/search?keyword=  — 用于知识图谱点击查询 */
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> search(@RequestParam String keyword) {
        KnowledgePoint kp = service.searchByKeyword(keyword);
        if (kp != null) {
            return ResponseEntity.ok(Map.of(
                "found", true,
                "id", kp.getId(),
                "title", kp.getTitle(),
                "content", kp.getContent(),
                "layer", kp.getLayer(),
                "category", kp.getCategory() != null ? kp.getCategory() : ""
            ));
        }
        return ResponseEntity.ok(Map.of(
            "found", false,
            "message", "暂未收录「" + keyword + "」的详细资料，请通过知识库页面添加。"
        ));
    }
}
