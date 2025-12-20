package Level02;

import java.util.Scanner;

public class InputReader {
    // Method nhập chuỗi từ bàn phím
    public String inputString() {

        // Tạo Scanner để đọc dữ liệu
        Scanner scanner = new Scanner(System.in);

        // Yêu cầu người dùng nhập chuỗi
        System.out.print("Enter a string: ");

        // Đọc cả dòng (có thể có khoảng trắng)
        String s = scanner.nextLine();

        // Trả về chuỗi đã nhập
        return s;
    }

}
