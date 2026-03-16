package com.example.studytaskmanager.repository;

import com.example.studytaskmanager.entity.Book;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** 教材テーブルに対する DB アクセスを担当します。 */
public interface BookRepository extends JpaRepository<Book, Long> {

  List<Book> findAllByOrderByUpdatedAtDescIdDesc();
}
