public class Book {

  private String isbn;
  private String title;
  private String author;

  // Constructor
  public Book(String isbn, String title, String author) {
    this.isbn = isbn;
    this.title = title;
    this.author = author;
  }

  // Getters (Encapsulation)
  public String getIsbn() {
    return isbn;
  }

  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public void setTitle(String newTitle) {
    this.title = newTitle;
  }

  // Display format
  @Override
  public String toString() {
    return "ISBN: " + isbn +
      " | Title: " + title +
      " | Author: " + author;
  }

}
