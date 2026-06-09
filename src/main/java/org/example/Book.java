package org.example;

public class Book {
    private String title;
    private String author;
    private String yearPublished;
    private String availabilityStatus;

    public Book(String author, String yearPublished, String availabilityStatus, String title) {
        this.author = author;
        this.yearPublished = yearPublished;
        this.availabilityStatus = availabilityStatus;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getYearPublished() {
        return yearPublished;
    }

    public void setYearPublished(String yearPublished) {
        this.yearPublished = yearPublished;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", yearPublished='" + yearPublished + '\'' +
                ", availabilityStatus='" + availabilityStatus + '\'' +
                '}';
    }
}
