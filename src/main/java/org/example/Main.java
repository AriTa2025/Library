package org.example;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book("George Orwell", "1949", "Available", "1984");
        Book b2 = new Book("J.K. Rowling", "1997", "Available", "Harry Potter");
        Book b3 = new Book("George Orwell", "1945", "Available", "Animal Farm");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        //  Display all books
        library.displayBooks();

        //  Search for books by author
        library.bookAuthor("George Orwell");

        //  Borrow a book
        library.borrowBook("1984");

        // Try borrowing the same book again
        library.borrowBook("1984");

        //  Return the book
        library.returnBook("1984");

        //  Remove a book
        library.removeBook("Animal Farm");

        //  Display all books again
        library.displayBooks();
    }
}
