package com.refly.back.education.service;

import com.refly.back.education.entity.SavedEducation;
import com.refly.back.education.repository.SavedEducationRepository;
import com.refly.back.user.entity.User;
import com.refly.back.user.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional (readOnly=true)
public class SavedEducationService {

    private final SavedEducationRepository savedEducationRepository;
    private final UserRepository userRepository;

    @Transactional
    // 찜 저장 (목록/상세에서 호출 가능)
    public void saveEducation(Long userId, String educationId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("유저를 찾을 수 없습니다. id=" + userId));

        boolean exists = savedEducationRepository.existsByUserAndEducationId(user, educationId);
        if (!exists) {
            SavedEducation savedEducation = SavedEducation.builder()
                    .user(user)
                    .educationId(educationId)
                    .build();

            savedEducationRepository.save(savedEducation);
        }
    }

    @Transactional // 클래스에 readOnly=true 달아뒀다면, 여기서 반드시 override
    // 찜 삭제 (마이페이지에서)
    public void deleteEducation(Long userId, String educationId) {
        if (educationId == null || educationId.trim().isEmpty()) {
            throw new IllegalArgumentException("educationId is required");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("유저를 찾을 수 없습니다. id=" + userId));
        // 2) 공백 제거 등 정규화
        String eid = educationId.trim();

        // 3) 삭제 실행 (삭제된 행 수 반환 권장)
        long deleted = savedEducationRepository.deleteByUserAndEducationId(user, eid);

    }


    // 찜 목록 조회
    public List<String> getSavedEducationIds(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("유저를 찾을 수 없습니다. id=" + userId));

        return savedEducationRepository.findByUser(user).stream()
                .map(SavedEducation::getEducationId)
                .toList();
    }
}



