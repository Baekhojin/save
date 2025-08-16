package com.refly.back.education.repository;

import com.refly.back.education.entity.SavedEducation;
import com.refly.back.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SavedEducationRepository extends JpaRepository<SavedEducation, Long> {
    List<SavedEducation> findByUser(User user);
    boolean existsByUserAndEducationId(User user, String educationId);
    long deleteByUserAndEducationId(User user, String educationId);
}





