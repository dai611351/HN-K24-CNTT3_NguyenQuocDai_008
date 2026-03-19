package rl.business;

import rl.entity.Book;

import java.util.*;
import java.util.stream.Collectors;

public class LibraryBusiness {
    private static LibraryBusiness instance;
    private List<Book> books;

    private LibraryBusiness() {
        books = new ArrayList<>();
    }

    public static LibraryBusiness getInstance() {
        if (instance == null) {
            instance = new LibraryBusiness();
        }
        return instance;
    }

    public void displayAll() {
        if (books.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        books.forEach(Book::displayData);
    }

    public boolean addBook(Book b) {
        boolean exists = books.stream()
                .anyMatch(book -> book.getBookId().equals(b.getBookId()));
        if (exists) return false;
        books.add(b);
        return true;
    }

    public Optional<Book> findById(String id) {
        return books.stream()
                .filter(b -> b.getBookId().equals(id))
                .findFirst();
    }

    public boolean deleteBook(String id) {
        Optional<Book> opt = findById(id);
        if (opt.isEmpty()) return false;

        if (!opt.get().isAvailable()) {
            System.out.println("Sách đang mượn, không xóa được!");
            return true;
        }

        books.remove(opt.get());
        return true;
    }

    public List<Book> searchByName(String keyword) {
        return books.stream()
                .filter(b -> b.getBookName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Book> sortByYearDesc() {
        return books.stream()
                .sorted((a, b) -> b.getYear() - a.getYear())
                .collect(Collectors.toList());
    }

    public void statistics() {
        long available = books.stream().filter(Book::isAvailable).count();
        long borrowed = books.size() - available;

        System.out.println("Sách có sẵn: " + available);
        System.out.println("Sách đang mượn: " + borrowed);
    }

    public List<Book> getBooks() {
        return books;
    }
}