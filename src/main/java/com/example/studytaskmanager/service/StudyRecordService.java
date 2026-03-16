package com.example.studytaskmanager.service;

import com.example.studytaskmanager.dto.StudyRecordDto;
import com.example.studytaskmanager.entity.Book;
import com.example.studytaskmanager.entity.StudyRecord;
import com.example.studytaskmanager.form.StudyRecordForm;
import com.example.studytaskmanager.repository.StudyRecordRepository;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/** 学習記録の登録・一覧取得・集計を担当します。 ホーム画面の学習時間サマリーも、このサービスの結果を利用します。 */
@Service
public class StudyRecordService {

  private static final Logger log = LoggerFactory.getLogger(StudyRecordService.class);

  private final StudyRecordRepository studyRecordRepository;
  private final BookService bookService;

  public StudyRecordService(StudyRecordRepository studyRecordRepository, BookService bookService) {
    this.studyRecordRepository = studyRecordRepository;
    this.bookService = bookService;
  }

  public List<StudyRecordDto> findAll() {
    return studyRecordRepository.findAllByOrderByStudyDateDescCreatedAtDesc().stream()
        .map(this::toDto)
        .toList();
  }

  @Transactional
  public void create(StudyRecordForm form) {
    Book book = bookService.findEntityById(form.getBookId());
    StudyRecord record = new StudyRecord();
    record.setBook(book);
    record.setStudyDate(form.getStudyDate());
    record.setStudyMinutes(form.getStudyMinutes());
    record.setContent(form.getContent().trim());
    studyRecordRepository.save(record);
    log.info(
        "Study record created. bookId={}, studyDate={}, minutes={}",
        book.getId(),
        form.getStudyDate(),
        form.getStudyMinutes());
  }

  public long getTodayStudyMinutes() {
    return studyRecordRepository.sumStudyMinutesByStudyDate(LocalDate.now());
  }

  public long getMonthlyStudyMinutes() {
    LocalDate now = LocalDate.now();
    return studyRecordRepository.sumStudyMinutesBetween(now.withDayOfMonth(1), now);
  }

  public String exportCsv() {
    // 学習記録一覧と同じデータを、そのまま CSV として扱える形式に変換します。
    StringBuilder builder = new StringBuilder();
    builder.append("id,book_title,study_date,study_minutes,content").append(System.lineSeparator());
    for (StudyRecordDto record : findAll()) {
      builder
          .append(record.id())
          .append(",")
          .append(escapeCsv(record.bookTitle()))
          .append(",")
          .append(record.studyDate())
          .append(",")
          .append(record.studyMinutes())
          .append(",")
          .append(escapeCsv(record.content()))
          .append(System.lineSeparator());
    }
    return builder.toString();
  }

  private StudyRecordDto toDto(StudyRecord record) {
    return new StudyRecordDto(
        record.getId(),
        record.getBook().getId(),
        record.getBook().getTitle(),
        record.getStudyDate(),
        record.getStudyMinutes(),
        record.getContent(),
        record.getCreatedAt());
  }

  private String escapeCsv(String value) {
    // CSV の区切りや改行を壊さないよう、ダブルクォートで囲んでエスケープします。
    String safeValue = value == null ? "" : value.replace("\"", "\"\"");
    return "\"" + safeValue + "\"";
  }
}
