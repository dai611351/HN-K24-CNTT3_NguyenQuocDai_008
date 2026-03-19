package rl.entity;

import java.util.Scanner;

public class Book {
    private String bookId;
    private String bookName;
    private String author;
    private int year;
    private String description;
    private boolean isAvailable;

    public Book() {
    }

    public Book(String bookId, String bookName, String author, int year, String description, boolean isAvailable) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.year = year;
        this.description = description;
        this.isAvailable = isAvailable;
    }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public void inputData(Scanner sc) {
        while (true) {
            System.out.print("Nhập mã sách (Bxxx): ");
            bookId = sc.nextLine();
            if (bookId.matches("B\\d{3}")) break;
            System.out.println("Sai định dạng!");
        }

        while (true) {
            System.out.print("Nhập tên sách: ");
            bookName = sc.nextLine();
            if (bookName.length() >= 5) break;
            System.out.println("Tên >= 5 ký tự!");
        }

        while (true) {
            System.out.print("Nhập tác giả: ");
            author = sc.nextLine();
            if (!author.trim().isEmpty()) break;
            System.out.println("Không được để trống!");
        }

        while (true) {
            try {
                System.out.print("Nhập năm xuất bản: ");
                year = Integer.parseInt(sc.nextLine());
                if (year > 1900 && year <= 2026) break;
            } catch (Exception e) {}
            System.out.println("Năm không hợp lệ!");
        }

        System.out.print("Nhập mô tả: ");
        description = sc.nextLine();

        isAvailable = true;
    }

    public void displayData() {
        System.out.printf("%-6s | %-20s | %-15s | %-5d | %-10s\n",
                bookId, bookName, author, year,
                isAvailable ? "Có sẵn" : "Đang mượn");
    }
}