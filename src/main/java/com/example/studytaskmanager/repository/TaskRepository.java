package com.example.studytaskmanager.repository;

import com.example.studytaskmanager.entity.Task;
import com.example.studytaskmanager.entity.TaskStatus;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

/** タスクテーブルに対する DB アクセスを担当します。 一覧取得時は教材も同時に読み込んで N+1 を避けています。 */
public interface TaskRepository extends JpaRepository<Task, Long> {

  @EntityGraph(attributePaths = "book")
  List<Task> findAllByOrderByStatusAscPriorityDescDueDateAscCreatedAtDesc();

  long countByStatus(TaskStatus status);

  long countByBook_Id(Long bookId);
}
