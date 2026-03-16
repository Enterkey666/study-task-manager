package com.example.studytaskmanager.controller;

import com.example.studytaskmanager.service.HomeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/** ホーム画面の表示を担当します。 ホームでは、各機能の件数や学習時間などのサマリーだけを扱います。 */
@Controller
public class HomeController {

  private final HomeService homeService;

  public HomeController(HomeService homeService) {
    this.homeService = homeService;
  }

  @GetMapping("/")
  public String index(Model model) {
    model.addAttribute("summary", homeService.getSummary());
    return "home/index";
  }
}
