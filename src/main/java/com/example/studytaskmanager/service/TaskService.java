package com.example.studytaskmanager.service;

import com.example.studytaskmanager.dto.TaskDto;
import com.example.studytaskmanager.entity.Book;
import com.example.studytaskmanager.entity.Task;
import com.example.studytaskmanager.entity.TaskStatus;
import com.example.studytaskmanager.exception.ResourceNotFoundException;
import com.example.studytaskmanager.form.TaskForm;
import com.example.studytaskmanager.repository.TaskRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/** タスク管理の業務処理を担当します。 登録・状態切替・削除といった、画面から見える操作をまとめています。 */
@Service
public class TaskService {

  private static final Logger log = LoggerFactory.getLogger(TaskService.class);

  private final TaskRepository taskRepository;
  private final BookService bookService;

  public TaskService(TaskRepository taskRepository, BookService bookService) {
    this.taskRepository = taskRepository;
    this.bookService = bookService;
  }

  public List<TaskDto> findAll() {
    return taskRepository.findAllByOrderByStatusAscPriorityDescDueDateAscCreatedAtDesc().stream()
        .map(this::toDto)
        .toList();
  }

  @Transactional
  public void create(TaskForm form) {
    Book book = bookService.findEntityById(form.getBookId());
    Task task = new Task();
    task.setBook(book);
    task.setTaskName(form.getTaskName().trim());
    task.setPriority(form.getPriority());
    task.setDueDate(form.getDueDate());
    task.setStatus(TaskStatus.TODO);
    taskRepository.save(task);
    log.info("Task created. taskName={}, bookId={}", task.getTaskName(), book.getId());
  }

  @Transactional
  public void toggleStatus(Long id) {
    Task task = findEntityById(id);
    // MVP では複雑な状態遷移を持たせず、TODO と DONE の2状態だけを往復させます。
    task.setStatus(task.getStatus() == TaskStatus.TODO ? TaskStatus.DONE : TaskStatus.TODO);
    taskRepository.save(task);
    log.info("Task toggled. id={}, status={}", id, task.getStatus());
  }

  @Transactional
  public void delete(Long id) {
    Task task = findEntityById(id);
    taskRepository.delete(task);
    log.info("Task deleted. id={}", id);
  }

  private Task findEntityById(Long id) {
    return taskRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("対象のタスクが見つかりません。id=" + id));
  }

  private TaskDto toDto(Task task) {
    return new TaskDto(
        task.getId(),
        task.getBook().getId(),
        task.getBook().getTitle(),
        task.getTaskName(),
        task.getPriority(),
        task.getDueDate(),
        task.getStatus(),
        task.getCreatedAt(),
        task.getUpdatedAt());
  }
}
