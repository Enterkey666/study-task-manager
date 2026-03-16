package com.example.studytaskmanager.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record StudyRecordDto(
    Long id,
    Long bookId,
    String bookTitle,
    LocalDate studyDate,
    Integer studyMinutes,
    String content,
    LocalDateTime createdAt) {}
