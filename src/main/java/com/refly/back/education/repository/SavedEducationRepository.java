package com.refly.back.education.repository;

import com.refly.back.education.entity.SavedEducation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SavedEducationRepository extends JpaRepository<SavedEducation, Long> {

    List<SavedEducation> findByUserId(Long userId);

    void deleteByUserIdAndEducationId(Long userId, String educationId);

    void deleteByUserIdAndEducationIdIn(Long userId, List<String> educationIds);
}

