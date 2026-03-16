package com.example.studytaskmanager.controller;

import com.example.studytaskmanager.entity.TaskPriority;
import com.example.studytaskmanager.form.TaskForm;
import com.example.studytaskmanager.service.BookService;
import com.example.studytaskmanager.service.TaskService;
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

/** タスク管理画面の入口です。 MVP では一覧、登録、完了切替、削除に機能を絞っています。 */
@Controller
@RequestMapping("/tasks")
public class TaskController {

  private final TaskService taskService;
  private final BookService bookService;

  public TaskController(TaskService taskService, BookService bookService) {
    this.taskService = taskService;
    this.bookService = bookService;
  }

  @ModelAttribute("priorities")
  public TaskPriority[] priorities() {
    return TaskPriority.values();
  }

  @GetMapping
  public String list(Model model) {
    model.addAttribute("tasks", taskService.findAll());
    return "tasks/list";
  }

  @GetMapping("/new")
  public String showCreateForm(Model model) {
    model.addAttribute("taskForm", new TaskForm());
    model.addAttribute("books", bookService.findAll());
    return "tasks/form";
  }

  @PostMapping
  public String create(
      @Valid @ModelAttribute("taskForm") TaskForm form,
      BindingResult bindingResult,
      Model model,
      RedirectAttributes redirectAttributes) {
    if (bindingResult.hasErrors()) {
      // セレクトボックス再描画のため、教材一覧を再設定します。
      model.addAttribute("books", bookService.findAll());
      return "tasks/form";
    }
    taskService.create(form);
    redirectAttributes.addFlashAttribute("successMessage", "タスクを登録しました。");
    return "redirect:/tasks";
  }

  @PostMapping("/{id}/toggle")
  public String toggleStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    // 画面を増やさず、一覧から完了/未完了をすぐ切り替えられるようにしています。
    taskService.toggleStatus(id);
    redirectAttributes.addFlashAttribute("successMessage", "タスク状態を更新しました。");
    return "redirect:/tasks";
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
    taskService.delete(id);
    redirectAttributes.addFlashAttribute("successMessage", "タスクを削除しました。");
    return "redirect:/tasks";
  }
}
