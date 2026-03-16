package com.example.studytaskmanager.repository;

import com.example.studytaskmanager.entity.StudyRecord;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/** 学習記録テーブルに対する DB アクセスを担当します。 合計学習時間のような集計クエリもここで提供します。 */
public interface StudyRecordRepository extends JpaRepository<StudyRecord, Long> {

  @EntityGraph(attributePaths = "book")
  List<StudyRecord> findAllByOrderByStudyDateDescCreatedAtDesc();

  @Query(
      """
            select coalesce(sum(sr.studyMinutes), 0)
            from StudyRecord sr
            where sr.studyDate = :studyDate
            """)
  long sumStudyMinutesByStudyDate(LocalDate studyDate);

  @Query(
      """
            select coalesce(sum(sr.studyMinutes), 0)
            from StudyRecord sr
            where sr.studyDate between :startDate and :endDate
            """)
  long sumStudyMinutesBetween(LocalDate startDate, LocalDate endDate);

  long countByBook_Id(Long bookId);
}
