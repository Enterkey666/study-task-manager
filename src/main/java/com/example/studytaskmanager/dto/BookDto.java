package com.example.studytaskmanager.dto;

import com.example.studytaskmanager.entity.BookStatus;
import java.time.LocalDateTime;

public record BookDto(
    Long id,
    String title,
    String category,
    BookStatus status,
    String memo,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {}
