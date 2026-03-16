package com.example.studytaskmanager.entity;

public enum TaskStatus {
  TODO("未完了"),
  DONE("完了");

  private final String label;

  TaskStatus(String label) {
    this.label = label;
  }

  public String getLabel() {
    return label;
  }
}
