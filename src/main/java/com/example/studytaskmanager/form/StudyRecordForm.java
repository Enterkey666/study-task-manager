package com.example.studytaskmanager.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class StudyRecordForm {

  @NotNull(message = "教材を選択してください。")
  private Long bookId;

  @NotNull(message = "学習日を入力してください。")
  @PastOrPresent(message = "学習日は未来日を指定できません。")
  private LocalDate studyDate;

  @NotNull(message = "学習時間を入力してください。")
  @Min(value = 1, message = "学習時間は1分以上で入力してください。")
  @Max(value = 1440, message = "学習時間は1440分以下で入力してください。")
  private Integer studyMinutes;

  @NotBlank(message = "学習内容は必須です。")
  @Size(max = 500, message = "学習内容は500文字以内で入力してください。")
  private String content;

  public Long getBookId() {
    return bookId;
  }

  public void setBookId(Long bookId) {
    this.bookId = bookId;
  }

  public LocalDate getStudyDate() {
    return studyDate;
  }

  public void setStudyDate(LocalDate studyDate) {
    this.studyDate = studyDate;
  }

  public Integer getStudyMinutes() {
    return studyMinutes;
  }

  public void setStudyMinutes(Integer studyMinutes) {
    this.studyMinutes = studyMinutes;
  }

  public String getContent() {
    return content;
  }

  public void setContent(String content) {
    this.content = content;
  }
}
