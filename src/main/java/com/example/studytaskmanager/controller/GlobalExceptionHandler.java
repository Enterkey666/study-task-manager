package com.example.studytaskmanager.controller;

import com.example.studytaskmanager.exception.BusinessException;
import com.example.studytaskmanager.exception.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/** 画面全体の例外処理をまとめるクラスです。 Controller ごとに try-catch を書かないようにして、責務を分離しています。 */
@ControllerAdvice
public class GlobalExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  @ExceptionHandler(ResourceNotFoundException.class)
  public String handleNotFound(
      ResourceNotFoundException ex, HttpServletRequest request, Model model) {
    log.warn("Resource not found. path={}, message={}", request.getRequestURI(), ex.getMessage());
    model.addAttribute("errorMessage", ex.getMessage());
    return "error/404";
  }

  @ExceptionHandler(BusinessException.class)
  public String handleBusiness(BusinessException ex, HttpServletRequest request, Model model) {
    log.warn("Business error. path={}, message={}", request.getRequestURI(), ex.getMessage());
    model.addAttribute("errorMessage", ex.getMessage());
    return "error/400";
  }

  @ExceptionHandler(Exception.class)
  public String handleUnexpected(Exception ex, HttpServletRequest request, Model model) {
    log.error("Unexpected error. path={}", request.getRequestURI(), ex);
    model.addAttribute("errorMessage", "システムエラーが発生しました。時間をおいて再度お試しください。");
    return "error/500";
  }
}
