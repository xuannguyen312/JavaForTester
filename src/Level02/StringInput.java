package Level02;

import java.util.Scanner;

public class StringInput {
    // Method nhập chuỗi từ bàn phím
    public String inputString() {

        // Tạo Scanner để đọc dữ liệu từ bàn phím
        Scanner scanner = new Scanner(System.in);

        // Yêu cầu người dùng nhập chuỗi
        System.out.print("Enter a string: ");

        // Đọc nguyên dòng (có thể chứa khoảng trắng)
        String s = scanner.nextLine();

        // Trả về chuỗi đã nhập
        return s;
    }
}
