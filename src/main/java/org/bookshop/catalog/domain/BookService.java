package org.bookshop.catalog.domain;

import org.springframework.stereotype.Service;

@Service
public class BookService {

  private final BookRepository bookRepo;

  public BookService(final BookRepository bookRepo) {
    this.bookRepo = bookRepo;
  }

  public Iterable<Book> viewBookList() {
    return bookRepo.findAll();
  }

  public Book viewBookDetails(String isbn) {
    return bookRepo.findByIsbn(isbn).orElseThrow(() -> new BookNotFoundException(isbn));
  }

  public Book addBookToCatalog(Book book) {
    if (bookRepo.existsByIsbn(book.isbn())) {
      throw new BookAlreadyExistsException(book.isbn());
    }

    return bookRepo.save(book);
  }

  public void removeBookFromCatalog(String isbn) {
    bookRepo.deleteByIsbn(isbn);
  }

  public Book editBookDetails(String isbn, Book book) {
    return bookRepo.findByIsbn(isbn)
        .map(b -> {
          var updated = new Book(
              b.id(),
              b.isbn(),
              book.title(),
              book.author(),
              book.price(),
              book.publisher(),
              b.createdDate(),
              b.lastModifiedDate(),
              b.version()
          );

          return bookRepo.save(updated);
        })
        .orElseGet(() -> addBookToCatalog(book));
  }
}
