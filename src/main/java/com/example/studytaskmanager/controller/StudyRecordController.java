package com.example.studytaskmanager.controller;

import com.example.studytaskmanager.form.StudyRecordForm;
import com.example.studytaskmanager.service.BookService;
import com.example.studytaskmanager.service.StudyRecordService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** 学習記録画面の入口です。 一覧表示と登録に加えて、簡単な CSV 出力もここから提供します。 */
@Controller
@RequestMapping("/records")
public class StudyRecordController {

  private final StudyRecordService studyRecordService;
  private final BookService bookService;

  public StudyRecordController(StudyRecordService studyRecordService, BookService bookService) {
    this.studyRecordService = studyRecordService;
    this.bookService = bookService;
  }

  @GetMapping
  public String list(Model model) {
    model.addAttribute("records", studyRecordService.findAll());
    return "records/list";
  }

  @GetMapping("/new")
  public String showCreateForm(Model model) {
    StudyRecordForm form = new StudyRecordForm();
    // 毎回入力しやすいように、初期値として今日の日付をセットします。
    form.setStudyDate(LocalDate.now());
    model.addAttribute("studyRecordForm", form);
    model.addAttribute("books", bookService.findAll());
    return "records/form";
  }

  @PostMapping
  public String create(
      @Valid @ModelAttribute("studyRecordForm") StudyRecordForm form,
      BindingResult bindingResult,
      Model model,
      RedirectAttributes redirectAttributes) {
    if (bindingResult.hasErrors()) {
      model.addAttribute("books", bookService.findAll());
      return "records/form";
    }
    studyRecordService.create(form);
    redirectAttributes.addFlashAttribute("successMessage", "学習記録を登録しました。");
    return "redirect:/records";
  }

  @GetMapping(value = "/export", produces = "text/csv; charset=UTF-8")
  @ResponseBody
  public ResponseEntity<String> export() {
    // MVP では画面上の複雑な条件指定はせず、一覧相当の内容をそのまま CSV 化します。
    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=study-records.csv")
        .contentType(new MediaType("text", "csv"))
        .body(studyRecordService.exportCsv());
  }
}
