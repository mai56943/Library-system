package libraryapp;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Book {
  public String bookID;
  public String bookISBN; // 13 digit 9555832902394
  public String bookAuthor;
  public String bookTitle;
  private static int id = 10000;

  // Store all created books by ISBN
  private static Map<String, Book> booksByISBN = new HashMap<>();
  private static Map<String, Book> booksByID = new HashMap<>();

  // constructor
  public Book() {
    Scanner in = new Scanner(System.in);

    // validate ISBN input
    while (true) {
      System.out.print("\nEnter book ISBN (13 digits) : ");
      this.bookISBN = in.nextLine();

      if (this.bookISBN.length() != 13) {
        System.out.println("Invalid ISBN. It should be 13 digits.");
      } else if (!this.bookISBN.matches("\\d+")) {
        System.out.println("Invalid ISBN. It should contain only digits.");
      } else {
        break;
      }
    }
    // check if ISBN already exists
    if (booksByISBN.containsKey(this.bookISBN)) {
      System.out.println("A book with this ISBN already exists. Using existing book details.");
      Book existingBook = booksByISBN.get(this.bookISBN);
      setBookID();
      this.bookTitle = existingBook.bookTitle;
      this.bookAuthor = existingBook.bookAuthor;
      return;
    } else {
      // register new book
      booksByISBN.put(this.bookISBN, this);
      setBookID();
      System.out.print("Enter book title : ");
      this.bookTitle = in.nextLine();

      System.out.print("Enter book author : ");
      this.bookAuthor = in.nextLine();
    }

    booksByID.put(this.bookID, this);

  }

  // generate id
  private void setBookID() {
    id++;
    this.bookID = "" + id;
  }

  // get book by ID
  public static Book getBookByID(String id) {
    return booksByID.get(id);
  }

  // public static void displayAllBooks() {
  // if (booksByID.isEmpty()) {
  // System.out.println("No books registered.");
  // return;
  // }
  // for (Book book : booksByID.values()) {
  // System.out.println(book.toString());
  // }
  // }

  // display book info
  @Override
  public String toString() {
    return "\nBook ID: " + bookID +
        ", Book ISBN: " + bookISBN +
        ", Book Title: " + bookTitle +
        ", Book Author: " + bookAuthor;
  }
}
