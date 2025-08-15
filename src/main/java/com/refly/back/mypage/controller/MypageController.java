package com.refly.back.mypage.controller;



import com.refly.back.education.dto.EducationResponseDto;
import com.refly.back.mypage.service.MypageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mypage")
@RequiredArgsConstructor
public class MypageController {

    private final MypageService mypageService;

    // 저장한 교육 목록 조회
    @GetMapping("/educations/saved")
    public List<EducationResponseDto> getSavedEducations() {
        Long mockUserId = 1L; // 로그인 전 임시 사용자
        return mypageService.getSavedEducations(mockUserId);
    }
}

