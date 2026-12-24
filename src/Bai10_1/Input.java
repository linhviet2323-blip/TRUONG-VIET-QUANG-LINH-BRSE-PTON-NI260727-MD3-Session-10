package Bai10_1;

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
    public static String inputName(String message) {
        while (true) {
            String name = inputString(message);
            if (name.matches("[\\p{L}\\p{M} ]+")) {
                return name;
            }
            System.out.println("Tên chỉ được chứa chữ cái !");
        }
    }
    public static int inputInt(String message) {
        while (true) {
            try {
                int value = Integer.parseInt(inputString(message));
                if (value >= 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Vui lòng nhập số nguyên >= 0 !");
        }
    }

    public static double inputDouble(String message) {
        while (true) {
            try {
                double value = Double.parseDouble(inputString(message));
                if (value >= 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Vui lòng nhập số thực từ >= 0 ");
        }
    }
}