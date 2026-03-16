package com.example.studytaskmanager.form;

import com.example.studytaskmanager.entity.BookStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BookForm {

  @NotBlank(message = "教材名は必須です。")
  @Size(max = 100, message = "教材名は100文字以内で入力してください。")
  private String title;

  @NotBlank(message = "カテゴリは必須です。")
  @Size(max = 50, message = "カテゴリは50文字以内で入力してください。")
  private String category;

  @NotNull(message = "学習状況を選択してください。")
  private BookStatus status;

  @Size(max = 500, message = "メモは500文字以内で入力してください。")
  private String memo;

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public BookStatus getStatus() {
    return status;
  }

  public void setStatus(BookStatus status) {
    this.status = status;
  }

  public String getMemo() {
    return memo;
  }

  public void setMemo(String memo) {
    this.memo = memo;
  }
}
