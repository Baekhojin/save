package com.refly.back.mypage.service;

import com.refly.back.education.dto.EducationResponseDto;

import com.refly.back.education.entity.SavedEducation;

import com.refly.back.education.repository.SavedEducationRepository;
import com.refly.back.education.service.EducationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MypageService {

    private final SavedEducationRepository savedEducationRepository;
    private final EducationService educationService; // 💡 의존성 주입

    public List<EducationResponseDto> getSavedEducations(Long userId) {
        List<String> savedIds = savedEducationRepository.findByUserId(userId).stream()
                .map(SavedEducation::getEducationId)
                .toList();

        return educationService.getDummyEducations().stream()
                .filter(e -> savedIds.contains(e.getId()))
                .toList();
    }


}