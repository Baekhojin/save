package com.refly.back.education.entity;

import com.refly.back.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "saved_education", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"userId", "educationId"})
})
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class SavedEducation {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name="education_id", nullable=false, length=100)
    private String educationId;

    @Column(name="created_at", insertable=false, updatable=false,
            columnDefinition="timestamp default current_timestamp")
    private LocalDateTime createdAt;
}
