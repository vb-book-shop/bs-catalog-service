package org.bookshop.catalog.web;

import org.bookshop.catalog.domain.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
public class BookJsonTest {

  @Autowired
  private JacksonTester<Book> tester;

  @Test
  void testSerialize() throws Exception {
    var book = Book.of("1234567890", "Title", "Author", 9.90, null);
    var json = tester.write(book);

    assertThat(json).extractingJsonPathStringValue("@.isbn").isEqualTo(book.isbn());
    assertThat(json).extractingJsonPathStringValue("@.title").isEqualTo(book.title());
    assertThat(json).extractingJsonPathStringValue("@.author").isEqualTo(book.author());
    assertThat(json).extractingJsonPathNumberValue("@.price").isEqualTo(book.price());
  }

  @Test
  void testDeserialize() throws Exception {
    var json = """
        {
          "isbn": "1234567890",
          "title": "Title",
          "author": "Author",
          "price": 9.90,
          "publisher": "ABC",
          "version": 0
        }
        """;

    var expected = Book.of("1234567890", "Title", "Author", 9.90, "ABC");

    assertThat(tester.parse(json))
        .usingRecursiveComparison()
        .isEqualTo(expected);
  }
}
