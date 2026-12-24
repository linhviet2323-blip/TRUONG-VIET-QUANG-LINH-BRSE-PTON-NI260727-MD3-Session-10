package Bai10_2;

import java.util.ArrayList;

public class Main {
    private static final ArrayList<Book> books = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("*************** MENU QUẢN LÝ SÁCH ***************");
            System.out.println("1. Thêm sách");
            System.out.println("2. Tìm kiếm sách");
            System.out.println("3. Hiển thị danh sách sách");
            System.out.println("4. Thoát");

            switch (Input.inputString("Lựa chọn của bạn:")) {
                case "1": addBook(); break;
                case "2": searchBook(); break;
                case "3": showBooks(); break;
                case "4": System.out.println("Tạm biệt!"); return;
                default:  System.out.println("Vui lòng chọn từ 1 đến 4 !");
            }
        }
    }

    private static void addBook() {
        String title = Input.inputString("Nhập tên sách:");
        String author = Input.inputString("Nhập tác giả:");
        int year = Input.inputYear("Nhập năm xuất bản:");
        books.add(new Book(title, author, year));
        System.out.println("Sách đã được thêm thành công.");
    }

    private static void searchBook() {
        String keyword = Input.inputString("Nhập tên sách để tìm kiếm:").toLowerCase();
        boolean found = false;

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sách.");
        }
    }

    private static void showBooks() {
        if (books.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }
}