package btvn;

public class Book {
    private String title;
    private String author;
    private double price;

    public Book() {
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public static void main(String[] args) {
        Book book = new Book();
        System.out.printf("Title: %s, Author: %s, Price: %.2f",book.title, book.author, book.price);
    }
}
