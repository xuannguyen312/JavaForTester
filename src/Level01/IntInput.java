package Level01;

import java.util.Scanner;

public class IntInput {
    // Method nhập số nguyên từ bàn phím
    public int inputInt() {

        Scanner scanner = new Scanner(System.in);
        int n; // chỉ khai báo, không gán giá trị

        while (true) { // Lặp đến khi nhập đúng
            System.out.print("Enter a positive integer: ");

            try {
                n = scanner.nextInt();  // Thử đọc số nguyên

                if (n < 0) {            // Kiểm tra số âm
                    System.out.println("Please enter a positive integer!");
                    continue;           // quay lại vòng lặp
                }

                break; // số hợp lệ → thoát vòng lặp

            } catch (Exception e) {      // Nếu nhập chữ hoặc ký tự đặc biệt
                System.out.println("Invalid input! Please enter an integer.");
                scanner.nextLine();       // Xóa buffer để nhập lại
            }
        }

        return n; // trả về số nguyên hợp lệ

    }

}
