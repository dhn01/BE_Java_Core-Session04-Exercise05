package vn.edu.rikkei.session04.ex05;

import java.util.Arrays;
import java.util.Scanner;

public class EmployeeSalaryBubbleSort {
    public static void main(String[] args) {

        // top nhân viên
        final int TOP_EMPLOYEES = 3;

        Scanner sc = new Scanner(System.in);

        System.out.println("--- BẢNG XẾP HẠNG LƯƠNG NHÂN SỰ BUBBLE SORT ---");
        int n;
        do {
            try {
                System.out.println("Nhập số kỹ sư (N): ");
                n = Integer.parseInt(sc.nextLine());
                if (n <= 0) {
                    System.err.println("Vui lòng nhập số người là số tự nhiên > 0");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số người là số tự nhiên > 0");
            }
        } while (true);

        // Bảng lương
        double[] salaries = new double[n];

        for (int i = 0; i < n; i++) {
            do {
                try {
                    System.out.printf("Lương Kỹ sư #%d: ", i);
                    salaries[i] = Double.parseDouble(sc.nextLine());
                    if (salaries[i] <= 0) {
                        System.err.println("Vui lòng nhập lương là một số thực > 0");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.err.println("Vui lòng nhập lương là một số thực > 0");
                }
            } while (true);
        }

        // Bảng lương ban đầu
        String unsortedSalaries = Arrays.toString(salaries);

        // Sắp xếp bảng lương
        boolean swapped = true;

        for (int i = 0; i < salaries.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < salaries.length - 1 - i; j++) {
                if (salaries[j] < salaries[j + 1]) {
                    swapped = true;
                    double temp = salaries[j];
                    salaries[j] = salaries[j + 1];
                    salaries[j + 1] = temp;
                }
            }

            if (!swapped) {
                break;
            }
        }

        // Bảng lương sau sắp xếp
        String sortedSalaries = Arrays.toString(salaries);

        // In bảng lương
        System.out.printf("""
                        +-------------------------------------------------------+
                        |            KẾT QUẢ SẮP XẾP LƯƠNG NHÂN SỰ              |
                        +-------------------------------------------------------+
                        | Lương ban đầu:     %s     |
                        | Lương giảm dần:    %s     |
                        |-------------------------------------------------------|
                        """,
                unsortedSalaries,
                sortedSalaries);

        for (int i = 0; i < n && i < TOP_EMPLOYEES; i++) {
            System.out.printf("| TOP %d Thu nhập:    %.2f Triệu VNĐ                    |\n",
                    i + 1,
                    salaries[i]);
        }

        System.out.print("+-------------------------------------------------------+");

        sc.close();
    }
}
