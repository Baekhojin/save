package com.refly.back.education.service;

import com.refly.back.education.dto.EducationResponseDto;
import com.refly.back.education.entity.SavedEducation;
import com.refly.back.education.repository.SavedEducationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EducationService {

    private final SavedEducationRepository savedEducationRepository;

    // ✅ 목록 조회
    public List<EducationResponseDto> getAllEducations() {
        return getDummyEducations(); // ← 나중에 Work24 API로 교체
    }

    // ✅ 상세 조회
    public EducationResponseDto getEducationById(String id) {
        return getDummyEducations().stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("해당 ID의 교육을 찾을 수 없습니다: " + id));
    }

    // ✅ 저장(공감)
    @Transactional
    public void saveEducation(Long userId, String educationId) {
        SavedEducation saved = SavedEducation.builder()
                .userId(userId)
                .educationId(educationId)
                .savedAt(LocalDateTime.now())
                .build();
        savedEducationRepository.save(saved);
    }

    // ✅ 저장 다건 삭제 (컨트롤러: DELETE /api/educations/save?ids=EDU001,EDU003)
    @Transactional
    public void deleteSavedEducations(Long userId, List<String> educationIds) {
        savedEducationRepository.deleteByUserIdAndEducationIdIn(userId, educationIds);
    }

    // === 임시 더미 데이터 (나중에 제거/교체) ===
    public List<EducationResponseDto> getDummyEducations() {
        return List.of(
                new EducationResponseDto("EDU001", "디지털 문해 교육", "서울시 마포구", "2025-08-20"),
                new EducationResponseDto("EDU002", "시니어 코딩 입문", "부산 해운대구", "2025-09-05"),
                new EducationResponseDto("EDU003", "노년층 스마트폰 활용법", "대구 수성구", "2025-08-30")
        );
    }
}
