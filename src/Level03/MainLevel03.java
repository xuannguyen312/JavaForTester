package Level03;

import Level02.StringInput;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainLevel03 {
    // Class Main là nơi chương trình bắt đầu chạy

        public static void main(String[] args) {

            System.out.println("=================Assignment 01 - Level 03: Find two numbers that add up to a target sum (return 1 pair)==========================");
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
            // BƯỚC 3: XUẤT KẾT QUẢ (chỉ trả về cặp đầu tiên tìm thấy)
            // ===============================
            // Nếu không tìm thấy kết quả
            if (result.length == 0) {
                System.out.println("No solution found");
            }
            // Nếu tìm thấy
            else {
                System.out.println("Result: [" + result[0] + ", " + result[1] + "]");
            }

            System.out.println("=================Assignment 01 - Level 03: Find two numbers that add up to a target sum (return all pairs)==========================");
            /* Ví dụ: mảng [4, 12, 32, 43, 98, 106]
            * 4+106=110
            * 12+98=110
            * Suy ra: có 2 cặp cộng lại bằng target
            * Nên in ra tất cả các cặp cộng lại bằng target trong mảng tăng dần
            * Cần nâng cấp thêm cho in ra các cặp có giá trị trùng cộng lại bằng target
            */
            TwoSumFinderAll finder2 = new TwoSumFinderAll();
            ArrayList<int[]> allResults = finder2.findAllTwoSum(numbers, target);

            if (allResults.isEmpty()) {
                System.out.println("No solution found");
            } else {
                System.out.println("All pairs with sum " + target + ":");
                for (int[] pair : allResults) {
                    System.out.println("[" + pair[0] + ", " + pair[1] + "]");
                }
            }


            System.out.println("=================Assignment 02 - Level 03: Longest Palindromic Substring==========================");
            // ===============================
            // BƯỚC 1: NHẬP DỮ LIỆU
            // ===============================
            StringInputValue inputOriginalString = new StringInputValue();
            String s = inputOriginalString.inputOriginalValue();

            // ===============================
            // BƯỚC 2: XỬ LÝ LOGIC
            // ===============================
            LongestPalindromeFinder finderResult = new LongestPalindromeFinder();
            String longestPalindrome = finderResult.findLongestPalindrome(s);

            // ===============================
            // BƯỚC 3: XUẤT KẾT QUẢ
            // ===============================
            System.out.println("Longest palindromic substring is: " + longestPalindrome);


        }
    }

