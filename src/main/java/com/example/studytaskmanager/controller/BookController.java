package com.example.studytaskmanager.controller;

import com.example.studytaskmanager.entity.BookStatus;
import com.example.studytaskmanager.form.BookForm;
import com.example.studytaskmanager.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** 教材管理画面の入口です。 入力チェック後の実際の登録・更新・削除は Service に委譲します。 */
@Controller
@RequestMapping("/books")
public class BookController {

  private final BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }

  @ModelAttribute("bookStatuses")
  public BookStatus[] bookStatuses() {
    return BookStatus.values();
  }

  @GetMapping
  public String list(Model model) {
    model.addAttribute("books", bookService.findAll());
    return "books/list";
  }

  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("bookForm", new BookForm());
    model.addAttribute("pageTitle", "教材登録");
    model.addAttribute("formAction", "/books");
    return "books/form";
  }

  @PostMapping
  public String create(
      @Valid @ModelAttribute("bookForm") BookForm form,
      BindingResult bindingResult,
      Model model,
      RedirectAttributes redirectAttributes) {
    // 入力エラー時は同じ入力画面を再表示します。
    if (bindingResult.hasErrors()) {
      model.addAttribute("pageTitle", "教材登録");
      model.addAttribute("formAction", "/books");
      return "books/form";
    }
    bookService.create(form);
    redirectAttributes.addFlashAttribute("successMessage", "教材を登録しました。");
    return "redirect:/books";
  }

  @GetMapping("/{id}/edit")
  public String showEditForm(@PathVariable Long id, Model model) {
    model.addAttribute("bookForm", bookService.getFormById(id));
    model.addAttribute("pageTitle", "教材編集");
    model.addAttribute("formAction", "/books/" + id);
    return "books/form";
  }

  @PostMapping("/{id}")
  public String update(
      @PathVariable Long id,
      @Valid @ModelAttribute("bookForm") BookForm form,
      BindingResult bindingResult,
      Model model,
      RedirectAttributes redirectAttributes) {
    // 更新時も新規登録時と同じフォームを使うため、タイトルと送信先だけ切り替えます。
    if (bindingResult.hasErrors()) {
      model.addAttribute("pageTitle", "教材編集");
      model.addAttribute("formAction", "/books/" + id);
      return "books/form";
    }
    bookService.update(id, form);
    redirectAttributes.addFlashAttribute("successMessage", "教材を更新しました。");
    return "redirect:/books";
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    bookService.delete(id);
    redirectAttributes.addFlashAttribute("successMessage", "教材を削除しました。");
    return "redirect:/books";
  }
}
