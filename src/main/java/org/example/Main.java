package org.example;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Java Programming", 45.00, "John Smith");
        Product product = new Book("Java Programming", 45.00, "John Smith");

        System.out.println(book.toString());
        System.out.println(product.toString());
        System.out.println(book.getAuthor());
    }
}