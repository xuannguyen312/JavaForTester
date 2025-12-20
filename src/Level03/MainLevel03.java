package Level03;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainLevel03 {
    // Class Main là nơi chương trình bắt đầu chạy

        public static void main(String[] args) {

            System.out.println("=================Assignment 01 - Level 03: Find two numbers that add up to a target sum==========================");
            // ===============================
            // BƯỚC 1: NHẬP DỮ LIỆU
            // ===============================

            // Tạo đối tượng nhập dữ liệu
            ArrayListInputDynamic inputList = new ArrayListInputDynamic();

            // Nhập danh sách số và sort theo tăng dần
            ArrayList<Integer> numbers = inputList.inputArrayList();
            System.out.println("Your original array is:" + numbers);
            Collections.sort(numbers);          // sắp xếp thứ tự tăng dần
            System.out.println("Your sorted array is:" +numbers);        // in danh sách đã sort
            /*
            Collections.sort(numbers) KHÔNG trả về giá trị
            → kiểu trả về là void
            📌 Nghĩa là:
            Nó chỉ sắp xếp trực tiếp (in-place) danh sách numbers
            Nó không tạo mảng mới
            Nó không có gì để println ra cả
             */


            // Nhập target
            int target = inputList.inputTarget();

            // ===============================
            // BƯỚC 2: XỬ LÝ LOGIC
            // ===============================

            // Tạo đối tượng xử lý Two Sum
            TwoSumFinder finder = new TwoSumFinder();

            // Tìm 2 vị trí có tổng bằng target
            int[] result = finder.findTwoSum(numbers, target);

            // ===============================
            // BƯỚC 3: XUẤT KẾT QUẢ
            // ===============================

            // Nếu không tìm thấy kết quả
            if (result.length == 0) {
                System.out.println("No solution found");
            }
            // Nếu tìm thấy
            else {
                System.out.println("Result: [" + result[0] + ", " + result[1] + "]");
            }

            
        }
    }

