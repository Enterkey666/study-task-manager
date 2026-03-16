package com.example.studytaskmanager.form;

import com.example.studytaskmanager.entity.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class TaskForm {

  @NotNull(message = "教材を選択してください。")
  private Long bookId;

  @NotBlank(message = "タスク名は必須です。")
  @Size(max = 100, message = "タスク名は100文字以内で入力してください。")
  private String taskName;

  @NotNull(message = "優先度を選択してください。")
  private TaskPriority priority;

  private LocalDate dueDate;

  public Long getBookId() {
    return bookId;
  }

  public void setBookId(Long bookId) {
    this.bookId = bookId;
  }

  public String getTaskName() {
    return taskName;
  }

  public void setTaskName(String taskName) {
    this.taskName = taskName;
  }

  public TaskPriority getPriority() {
    return priority;
  }

  public void setPriority(TaskPriority priority) {
    this.priority = priority;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public void setDueDate(LocalDate dueDate) {
    this.dueDate = dueDate;
  }
}
