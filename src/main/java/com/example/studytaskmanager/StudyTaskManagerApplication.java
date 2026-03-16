package com.example.studytaskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Study Task Manager の起動クラスです。 Spring Boot はこのクラスを起点に、Controller や Service などの Bean を読み込みます。 */
@SpringBootApplication
public class StudyTaskManagerApplication {

  public static void main(String[] args) {
    SpringApplication.run(StudyTaskManagerApplication.class, args);
  }
}
