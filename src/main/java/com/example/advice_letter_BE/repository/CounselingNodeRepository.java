package com.example.advice_letter_BE.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.advice_letter_BE.model.CounselingNode;
public interface CounselingNodeRepository extends JpaRepository<CounselingNode, Long> {
    List<CounselingNode> findByParentId(Long parentId);
    List<CounselingNode> findByParentIdIsNull();
}