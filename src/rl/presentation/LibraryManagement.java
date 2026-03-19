package rl.presentation;

import rl.business.LibraryBusiness;
import rl.entity.Book;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryBusiness lib = LibraryBusiness.getInstance();

        do {
            System.out.println("------------ QUẢN LÝ KHO SÁCH ------------");
            System.out.println("1. Hiển thị danh sách toàn bộ sách");
            System.out.println("2. Thêm mới xếch");
            System.out.println("3. Cập nhật thông tin sách theo mã");
            System.out.println("4. Xóa sách theo mã");
            System.out.println("5. Tìm kiếm sách theo tên tác giả");
            System.out.println("6. Thống kê tình trạng sách");
            System.out.println("7. Sắp xếp sách theo năm xuaats băắn");
            System.out.println("8. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    lib.displayAll();
                    break;
                case 2:
                    do {
                        Book b = new Book();
                        b.inputData(sc);

                        if (!lib.addBook(b)) {
                            System.out.println("Mã sách đã tồn tại!");
                        }

                        System.out.print("Tiếp tục? (Y/N): ");
                    } while (sc.nextLine().equalsIgnoreCase("Y"));
                    break;
                case 3:
                    System.out.print("Nhập mã: ");
                    String id = sc.nextLine();

                    Optional<Book> opt = lib.findById(id);
                    if (opt.isEmpty()) {
                        System.out.println("Mã không tồn tại!");
                        break;
                    }
                    Book book = opt.get();

                    System.out.print("Tên mới (Enter bỏ qua): ");
                    String name = sc.nextLine();
                    if (!name.isEmpty()) book.setBookName(name);

                    System.out.print("Tác giả mới: ");
                    String author = sc.nextLine();
                    if (!author.isEmpty()) book.setAuthor(author);

                    System.out.print("Năm: ");
                    String yearStr = sc.nextLine();
                    if (!yearStr.isEmpty()) book.setYear(Integer.parseInt(yearStr));

                    break;

                case 4:
                    System.out.print("Nhập mã: ");
                    String delId = sc.nextLine();
                    if (!lib.deleteBook(delId)) {
                        System.out.println("Mã không tồn tại!");
                    }
                    break;

                case 5:
                    System.out.print("Nhập từ khóa: ");
                    String key = sc.nextLine();

                    List<Book> result = lib.searchByName(key);
                    result.forEach(Book::displayData);
                    System.out.println("Tìm thấy: " + result.size());
                    break;

                case 6:
                    lib.statistics();
                    break;

                case 7:
                    lib.sortByYearDesc().forEach(Book::displayData);
                    break;

                case 8:
                    System.exit(0);
            }

        } while (true);
    }
}