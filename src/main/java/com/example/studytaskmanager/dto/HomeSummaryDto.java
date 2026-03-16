package com.example.studytaskmanager.dto;

public record HomeSummaryDto(
    long incompleteTaskCount, long todayStudyMinutes, long monthlyStudyMinutes, long bookCount) {}
