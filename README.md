# Library-system

The API should allow API user to perform the following actions:
1. Register a new borrower to the library.
2. Register a new book to the library.
3. Get a list of all books in the library.
The API should allow API user to perform the following actions on behalf of a borrower:
1. Borrow a book with a particular book id (refer Book in Data Models).
2. Return a borrowed book.

Data Models
Borrower should have a unique id, a name and an email address
Book should have a unique id, an ISBN number, a title, and an author
ISBN number uniquely identifies a book in the following way:
- 2 books with the same title and same author but different ISBN numbers are considered
as different books
- 2 books with the same ISBN numbers must have the same title and same author
Multiple copies of books with same ISBN number are allowed in the system

- ISBN number should be 13 digit number (exp: 9555832902391)
