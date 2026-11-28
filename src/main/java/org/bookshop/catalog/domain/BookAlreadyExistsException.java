package org.bookshop.catalog.domain;

public class BookAlreadyExistsException extends RuntimeException {

  public BookAlreadyExistsException(final String isbn) {
    super("A book with ISBN " + isbn + " already exists.");
  }
}
