package com.example.studytaskmanager.service;

import com.example.studytaskmanager.dto.HomeSummaryDto;
import com.example.studytaskmanager.entity.TaskStatus;
import com.example.studytaskmanager.repository.BookRepository;
import com.example.studytaskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

/** ホーム画面に必要な集計値だけを返すサービスです。 画面側で集計ロジックを持たないようにするため、件数計算はここに寄せています。 */
@Service
public class HomeService {

  private final TaskRepository taskRepository;
  private final StudyRecordService studyRecordService;
  private final BookRepository bookRepository;

  public HomeService(
      TaskRepository taskRepository,
      StudyRecordService studyRecordService,
      BookRepository bookRepository) {
    this.taskRepository = taskRepository;
    this.studyRecordService = studyRecordService;
    this.bookRepository = bookRepository;
  }

  public HomeSummaryDto getSummary() {
    return new HomeSummaryDto(
        taskRepository.countByStatus(TaskStatus.TODO),
        studyRecordService.getTodayStudyMinutes(),
        studyRecordService.getMonthlyStudyMinutes(),
        bookRepository.count());
  }
}
