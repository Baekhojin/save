package com.refly.back.education.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EducationResponseDto {
    private String id;          // 외부 교육 ID 또는 임의 ID
    private String title;       // 교육 제목
    private String location;    // 장소
    private String date;        // 교육 날짜 (String 또는 LocalDate)
}
