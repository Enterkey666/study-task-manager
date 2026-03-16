package com.example.studytaskmanager.service;

import com.example.studytaskmanager.dto.BookDto;
import com.example.studytaskmanager.entity.Book;
import com.example.studytaskmanager.exception.BusinessException;
import com.example.studytaskmanager.exception.ResourceNotFoundException;
import com.example.studytaskmanager.form.BookForm;
import com.example.studytaskmanager.repository.BookRepository;
import com.example.studytaskmanager.repository.StudyRecordRepository;
import com.example.studytaskmanager.repository.TaskRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/** 教材に関する業務処理を担当します。 Controller から見たときに「教材をどう扱うか」をまとめた窓口になるクラスです。 */
@Service
public class BookService {

  private static final Logger log = LoggerFactory.getLogger(BookService.class);

  private final BookRepository bookRepository;
  private final TaskRepository taskRepository;
  private final StudyRecordRepository studyRecordRepository;

  public BookService(
      BookRepository bookRepository,
      TaskRepository taskRepository,
      StudyRecordRepository studyRecordRepository) {
    this.bookRepository = bookRepository;
    this.taskRepository = taskRepository;
    this.studyRecordRepository = studyRecordRepository;
  }

  public List<BookDto> findAll() {
    return bookRepository.findAllByOrderByUpdatedAtDescIdDesc().stream().map(this::toDto).toList();
  }

  public BookForm getFormById(Long id) {
    Book book = findEntityById(id);
    BookForm form = new BookForm();
    form.setTitle(book.getTitle());
    form.setCategory(book.getCategory());
    form.setStatus(book.getStatus());
    form.setMemo(book.getMemo());
    return form;
  }

  @Transactional
  public void create(BookForm form) {
    Book book = new Book();
    apply(book, form);
    bookRepository.save(book);
    log.info("Book created. title={}", book.getTitle());
  }

  @Transactional
  public void update(Long id, BookForm form) {
    Book book = findEntityById(id);
    apply(book, form);
    bookRepository.save(book);
    log.info("Book updated. id={}", id);
  }

  @Transactional
  public void delete(Long id) {
    Book book = findEntityById(id);
    // 関連データがある教材を消すと学習履歴の整合性が崩れるため、事前にチェックします。
    if (taskRepository.countByBook_Id(id) > 0 || studyRecordRepository.countByBook_Id(id) > 0) {
      throw new BusinessException("タスクまたは学習記録が紐づく教材は削除できません。先に関連データを整理してください。");
    }
    bookRepository.delete(book);
    log.info("Book deleted. id={}", id);
  }

  public Book findEntityById(Long id) {
    return bookRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("対象の教材が見つかりません。id=" + id));
  }

  private void apply(Book book, BookForm form) {
    // Controller ではなく Service で整形することで、入力の正規化を一箇所に集めます。
    book.setTitle(form.getTitle().trim());
    book.setCategory(form.getCategory().trim());
    book.setStatus(form.getStatus());
    book.setMemo(form.getMemo() == null || form.getMemo().isBlank() ? null : form.getMemo().trim());
  }

  private BookDto toDto(Book book) {
    return new BookDto(
        book.getId(),
        book.getTitle(),
        book.getCategory(),
        book.getStatus(),
        book.getMemo(),
        book.getCreatedAt(),
        book.getUpdatedAt());
  }
}
