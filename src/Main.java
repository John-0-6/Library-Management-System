import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    LibraryManager manager = new LibraryManager();

    boolean running = true;

    while (running) {
      System.out.println("\n--- Library Management System ---");
      System.out.println("1. Add Book");
      System.out.println("2. Display All Books");
      System.out.println("3. Search Book by ISBN");
      System.out.println("4. Change Title");
      System.out.println("5. Exit");
      System.out.print("Choose an option: ");

      int choice = scanner.nextInt();
      scanner.nextLine(); // clear buffer

      switch (choice) {
        case 1:
          System.out.print("Enter ISBN: ");
          String isbn = scanner.nextLine();

          System.out.print("Enter Title: ");
          String title = scanner.nextLine();

          System.out.print("Enter Author: ");
          String author = scanner.nextLine();

          Book book = new Book(isbn, title, author);
          manager.addBook(book);
          break;

        case 2:
          manager.displayAllBooks();
          break;

        case 3:
          System.out.print("Enter ISBN to search: ");
          String searchIsbn = scanner.nextLine();

          Book foundBook = manager.searchByIsbn(searchIsbn);
          if (foundBook != null) {
            System.out.println("Book found:");
            System.out.println(foundBook);
          } else {
            System.out.println("Book not found.");
          }
          break;

        case 4:
          System.out.print("Enter the ISBN: ");
          String isbnTitle = scanner.nextLine();
          System.out.print("Enter new Title: ");
          String newTitle = scanner.nextLine();
          manager.changeTitle(isbnTitle, newTitle);
          break;

        case 5:
          running = false;
          System.out.println("Exiting program...");
          break;


        default:
          System.out.println("Invalid choice.");
      }
    }

    scanner.close();
  }
}
