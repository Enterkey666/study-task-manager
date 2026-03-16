package com.example.studytaskmanager.dto;

import com.example.studytaskmanager.entity.TaskPriority;
import com.example.studytaskmanager.entity.TaskStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record TaskDto(
    Long id,
    Long bookId,
    String bookTitle,
    String taskName,
    TaskPriority priority,
    LocalDate dueDate,
    TaskStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {}
