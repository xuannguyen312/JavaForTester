package Level01;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListInput {
    public ArrayList<Integer> inputArrayList() {
        // Tạo đối tượng Scanner để đọc input từ bàn phím (System.in)
        Scanner scanner = new Scanner(System.in);
        // Khởi tạo một ArrayList rỗng để lưu các số người dùng nhập
        ArrayList<Integer> list = new ArrayList<>();

        // Thông báo hướng dẫn người dùng nhập dữ liệu
        System.out.println("Enter numbers (type 'q' to stop):");

        // Vòng lặp tiếp tục chạy khi input tiếp theo là số nguyên
        // scanner.hasNextInt() sẽ:
        // - Trả về true nếu input là số
        // - Trả về false nếu input không phải số (ví dụ: 'q')
        while (scanner.hasNextInt()) {
            // Lấy giá trị số nguyên người dùng vừa nhập gán vào biến value
            int value = scanner.nextInt();
            // Thêm giá trị vừa nhập vào ArrayList
            list.add(value);
        }

        return list;
    }
}
