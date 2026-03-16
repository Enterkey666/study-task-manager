package com.example.studytaskmanager.entity;

public enum BookStatus {
  NOT_STARTED("未着手"),
  IN_PROGRESS("学習中"),
  COMPLETED("完了");

  private final String label;

  BookStatus(String label) {
    this.label = label;
  }

  public String getLabel() {
    return label;
  }
}
