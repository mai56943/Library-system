package libraryapp;

import java.util.Scanner;

public class LibraryApp {
  static int numOfBooks = 0;

  public static void main(String[] args) {

    Scanner in = new Scanner(System.in);
    // register book
    // Book book = new Book();
    // System.out.println(book.toString());

    // register borrower
    // Borrower borrower = new Borrower();
    // System.out.println(borrower.toString());

    System.out.print("\nEnter number of books to register : ");
    while (true) {
      if (in.hasNextInt()) {
        numOfBooks = in.nextInt();
        break;
      } else {
        System.out.print("Invalid number. Please enter again : ");
        in.next();
      }
    }

    // register books
    Book[] books = new Book[numOfBooks];
    for (int n = 0; n < numOfBooks; n++) {
      System.out.println("\nRegistering book " + (n + 1) + " :");
      books[n] = new Book();
    }

    // display all books
    System.out.println("\nBOOKS LIST :");
    // Book.displayAllBooks();
    for (int n = 0; n < numOfBooks; n++) {
      System.out.println(books[n].toString());
    }

    Borrower borrower = new Borrower();
    System.out.println(borrower);

    while (true) {
      System.out.println("\n===== MENU =====");
      System.out.println("1. Borrow a book");
      System.out.println("2. Return a book");
      System.out.println("3. View borrowed books");
      System.out.println("0. Exit");
      System.out.print("Choose option: ");

      int option = in.nextInt();
      in.nextLine();

      switch (option) {
        case 1:
          borrower.borrowBook();
          break;
        case 2:
          borrower.returnBook();
          break;
        case 3:
          borrower.listBorrowedBooks();
          break;
        case 0:
          System.out.println("EXIT");
          return;
        default:
          System.out.println("Invalid choice.");
      }
    }
  }
}
