package libraryapp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Borrower {

  private String borrowerName;
  private String borrowerID;
  private String borrowerEmail;
  private static int id = 10000;

  // private Book borrowedBook; // the book currently borrowed
  // Borrower can borrow multiple books
  private Set<String> borrowedBookIDs = new HashSet<>();

  // constructor : prompt enter borrower's name and email
  public Borrower() {
    Scanner in = new Scanner(System.in);
    System.out.print("\nEnter borrower name : ");
    this.borrowerName = in.nextLine();

    System.out.print("Enter borrower email : ");
    this.borrowerEmail = in.nextLine();

    setBorrowerID();
  }

  // generate id
  private void setBorrowerID() {
    id++;
    this.borrowerID = "" + id;
  }

  // borrow book method
  public void borrowBook() {
    Scanner in = new Scanner(System.in);

    System.out.print("\nEnter book ID to borrow : ");
    String id = in.nextLine();

    // Find book inside Book registry
    Book book = Book.getBookByID(id);

    if (book == null) {
      System.out.println("Book ID not found.");
      return;
    }

    if (borrowedBookIDs.contains(id)) {
      System.out.println("You have already borrowed a book");
      return;
    } else {
      // successfully borrow book
      borrowedBookIDs.add(id);
      System.out.println("You have borrowed the book: " + book.bookTitle);
    }
  }

  // return book method
  public void returnBook() {
    Scanner in = new Scanner(System.in);

    System.out.println("\nEnter book ID to return : ");
    String id = in.nextLine();

    if (!borrowedBookIDs.contains(id)) {
      System.out.println("You have not borrowed this book.");
      return;
    }

    borrowedBookIDs.remove(id);
    System.out.println("You have returned the book: " + Book.getBookByID(id).bookTitle);
  }

  // list borrowed books
  public void listBorrowedBooks() {
    if (borrowedBookIDs.isEmpty()) {
      System.out.println("\nNo books borrowed.");
      return;
    }

    System.out.println("\nYour Borrowed Books:");
    for (String id : borrowedBookIDs) {
      System.out.println("- " + Book.getBookByID(id).bookTitle);
    }
  }

  // display borrower info
  @Override
  public String toString() {
    return "\nBORROWER DETAILS : \nBorrower Name: " + borrowerName +
        "\nBorrower ID: " + borrowerID +
        "\nBorrower Email: " + borrowerEmail;
  }

}
