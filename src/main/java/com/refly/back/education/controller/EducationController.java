package com.refly.back.education.controller;

import com.refly.back.education.dto.EducationResponseDto;
import com.refly.back.education.service.EducationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/educations")
@RequiredArgsConstructor
public class EducationController {

    private final EducationService educationService;


    //목록조회
    @GetMapping
    public List<EducationResponseDto> getAllEducations() {
        return educationService.getAllEducations();
    }

    // 상세조회
    @GetMapping("/{id}")
    public EducationResponseDto getEducationById(@PathVariable String id) {
        return educationService.getEducationById(id);
    }

    //저장

    @PostMapping("/{id}/save")
    public ResponseEntity<String> saveEducation(@PathVariable String id) {
        Long mockUserId = 1L; // 로그인 구현 전, 임시 사용자 ID
        String mockNickname = "홍길동"; //로그인 구현 전, 임시 사용자 닉네임
        educationService.saveEducation(mockUserId, id);
        return ResponseEntity.ok("교육이 저장되었습니다.");
    }

    @DeleteMapping("/save")
    public ResponseEntity<String> deleteSavedEducations(@RequestParam List<String> ids) {
        Long mockUserId = 1L; // 로그인 도입 전
        educationService.deleteSavedEducations(mockUserId, ids);
        return ResponseEntity.ok("선택한 교육 저장이 삭제되었습니다.");
    }


}
