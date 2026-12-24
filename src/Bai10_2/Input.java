package Bai10_2;

import java.time.Year;
import java.util.Scanner;

public class Input {
    private static final Scanner sc = new Scanner(System.in);

    public static String inputString(String message) {
        while (true) {
            System.out.println(message);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Vui lòng ko để trống !");
        }
    }

    public static int inputYear(String message) {
        int currentYear = Year.now().getValue();
        while (true) {
            try {
                int year = Integer.parseInt(inputString(message));
                if (year > 0 && year <= currentYear) {
                    return year;
                }
                System.out.println("Năm phải từ 1 đến " + currentYear + " !");
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên !");
            }
        }
    }
}