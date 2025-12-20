package Level03;

import java.util.Scanner;

public class StringInputValue {
    // Method nhập chuỗi từ bàn phím
    public String inputOriginalValue() {

        // Tạo Scanner để đọc dữ liệu từ bàn phím
        Scanner scanner = new Scanner(System.in);

        // Yêu cầu người dùng nhập chuỗi
        System.out.print("Enter a string: ");

        // Đọc chuỗi
        String s = scanner.nextLine();

        // Trả về chuỗi đã nhập
        return s;
    }


}
