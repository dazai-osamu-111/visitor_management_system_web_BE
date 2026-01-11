package com.example.advice_letter_BE.controller;

import com.example.advice_letter_BE.model.CounselingNode;
import com.example.advice_letter_BE.repository.CounselingNodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/counseling")
public class CounselingController {

    @Autowired private CounselingNodeRepository repo;

    @GetMapping("/roots")
    public List<CounselingNode> getRoots() {
        return repo.findByParentIdIsNull();
    }

    @GetMapping("/next/{parentId}")
    public List<CounselingNode> getNext(@PathVariable Long parentId) {
        return repo.findByParentId(parentId);
    }

    @PostMapping("/add")
    public CounselingNode addNode(@RequestBody CounselingNode node) {
        return repo.save(node);
    }
}