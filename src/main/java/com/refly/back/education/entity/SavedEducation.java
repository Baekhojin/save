package com.refly.back.education.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "saved_education")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SavedEducation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // PK

    @Column(nullable = false)
    private Long userId; // 로그인 전에는 1L 고정

    @Column(nullable = false)
    private String educationId; // 교육 ID

    @Column(nullable = false)
    private LocalDateTime savedAt; // 저장 시각
}
