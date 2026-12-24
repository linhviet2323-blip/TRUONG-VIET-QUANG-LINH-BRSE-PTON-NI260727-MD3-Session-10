package Bai10_1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        String choice;

        do {
            String name = Input.inputName("Nhập tên sinh viên:");
            int age = Input.inputInt("Nhập tuổi sinh viên:");
            double gpa = Input.inputDouble("Nhập điểm trung bình sinh viên:");
            students.add(new Student(name, age, gpa));

            choice = Input.inputString("Bạn có muốn thêm sinh viên khác? (y/n):");
        } while (choice.equalsIgnoreCase("y"));

        System.out.println("\nDanh sách sinh viên:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}