package Level03;

import java.util.ArrayList;
import java.util.Scanner;

    // Class này CHỈ dùng để nhập dữ liệu từ bàn phím
    public class ArrayListInputDynamic {

        // Method nhập danh sách số nguyên bằng ArrayList
        public ArrayList<Integer> inputArrayList() {

            // Tạo Scanner để đọc dữ liệu từ bàn phím (System.in)
            Scanner scanner = new Scanner(System.in);

            // Tạo một ArrayList rỗng để lưu các số người dùng nhập
            ArrayList<Integer> numbers = new ArrayList<>();

            // Hướng dẫn người dùng cách nhập
            System.out.println("Enter numbers (sorted ascending). Type 'q' to stop:");

            //👉 scanner.hasNextInt() KHÔNG kiểm tra phần tử tiếp theo của mảng 👉 Vì lúc này CHƯA CÓ mảng nào cả
            // hasNextInt() kiểm tra dữ liệu tiếp theo người dùng nhập vào có phải là số nguyên không:
            // - true  → nếu người dùng nhập số
            // - false → nếu nhập chữ (ví dụ: q)
            while (scanner.hasNextInt()) {

                // Đọc số nguyên người dùng vừa nhập
                int value = scanner.nextInt();

                // Thêm số vừa nhập vào cuối ArrayList
                numbers.add(value);
            }

            // Sau khi nhập 'q', ký tự này vẫn còn trong Scanner
            // Dòng này dùng để đọc và loại bỏ ký tự dư đó
            scanner.nextLine();

            // Trả về danh sách số đã nhập xong
            return numbers;
        }

        // Method nhập giá trị target
        public int inputTarget() {

            Scanner scanner = new Scanner(System.in);
            int target = 0;
            boolean valid = false;

            while (!valid) {
                System.out.print("Enter target (integer only): ");
                try {
                    target = scanner.nextInt();
                    valid = true; // đọc thành công → thoát vòng lặp
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Invalid input! Please enter an integer.");
                    scanner.nextLine(); // loại bỏ ký tự không hợp lệ trong buffer
                }
            }
            return target;
        }
    }


