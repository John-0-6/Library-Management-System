import java.util.ArrayList;

public class LibraryManager {

  private ArrayList<Book> books;


  // Constructor
  public LibraryManager() {
    books = new ArrayList<>();
  }

  // Add book
  public void addBook(Book book) {
    books.add(book);
    System.out.println("Book added successfully.");
  }

  // Display all books
  public void displayAllBooks() {
    if (books.isEmpty()) {
      System.out.println("No books available.");
      return;
    }

    for(Book book : books){
      System.out.println(book);
    }
  }


  // Search by ISBN
  public Book searchByIsbn(String isbn) {
    for (Book book : books) {
      if (book.getIsbn().equals(isbn)) {
        return book;
      }
    }
    return null;
  }

  public void changeTitle(String isbnTitle, String newTitle){
    for (Book book : books) {
      if (book.getIsbn().equals(isbnTitle)) {
        book.setTitle(newTitle);
        return;
      }
    }
  }
}
