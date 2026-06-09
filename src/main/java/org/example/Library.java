package org.example;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    public void addBook (Book newBook){
        books.add(newBook);
        System.out.println("Book added to the list ");
    }
    public void removeBook (String title){
        for(Book b: books){ //first object, then chosen name, divided by the books stored/array list
            if(b.getTitle().equalsIgnoreCase(title)){
                books.remove(b);
                System.out.println("Book has been removed from the list ");
                return; // stop here
            }
        }
        System.out.println("Book not found ");
    }
    public void bookAuthor (String author){
        boolean found = false;
        for (Book b: books){
            if(b.getAuthor().equalsIgnoreCase(author)){
                System.out.println("Book found by author " + b);
                found=true;
            }
        }
        if(found==false){
            System.out.println("No books found by this author");
        }
    }
    public void borrowBook(String title){
        for(Book b:books){
            if (b.getTitle().equalsIgnoreCase(title)) {
                if (b.getAvailabilityStatus().equalsIgnoreCase("Available")) {
                    b.setAvailabilityStatus("Borrowed");
                    System.out.println("You have borrowed book " + title);
                } else {
                    System.out.println("The book is already borrowed");
                }
                return;
            }
        }
    }
   public void returnBook(String title){
        for(Book b: books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                if (b.getAvailabilityStatus().equalsIgnoreCase("Borrowed")) {
                    b.setAvailabilityStatus("Available");
                    System.out.println("You have returned book: " + title);
                } else {
                    System.out.println("This book wasn't borrowed");
                }
                return;
            }
        }
        System.out.println("Book is not found");
        }


        public void displayBooks(){
            System.out.println("All of the books: ");
        for(Book b:books){
            System.out.println(b + " ");
        }
        }
    }



