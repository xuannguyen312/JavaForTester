package Level01;

import java.util.ArrayList;
import java.util.Scanner;

public class mainLevel01 {
    public static void main(String[] args) {

        //Bài 01: Xoá nguyên âm trong chuỗi
        System.out.println("=================Assignment 01 - Level 01: Remove Vowels==========================");
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the value:");
        String inputValue = sc.nextLine();
        //Option 01: Không dùng replaceAll
        String outputValue = removeVowelsFunction.removeVowels(inputValue);
        System.out.println("The Final Result: " + outputValue);//outputValue là biến String, ko dùng trực tiếp ".removeVowels02()"
        //Option 02: Dùng replaceAll
        RemoveVowelsFunction02 finalOutput = new RemoveVowelsFunction02();
        System.out.println("The Final Output: " + finalOutput.removeVowels02(inputValue));//finalOutput là đối tượng nên dùng trực tiếp ".removeVowels02()"


        System.out.println("=================Assignment 02 - Level 01: Find Second Large Value==========================");

        //Bài 02: Tìm số nguyên lớn thứ hai trong mảng
        // ===============================
        // BƯỚC 1: NHẬP DỮ LIỆU
        // ===============================

        // Tạo đối tượng ArrayListInput để gọi chức năng nhập mảng
        ArrayListInput input = new ArrayListInput();
        // Gọi method inputArrayList() để người dùng nhập dữ liệu
        // Kết quả trả về là một ArrayList<Integer>
        ArrayList<Integer> list = input.inputArrayList();

        // ===============================
        // BƯỚC 2: XỬ LÝ LOGIC
        // ===============================
        // Tạo đối tượng SecondLargestFinder để dùng hàm tìm số lớn thứ hai trong mảng
        SecondLargestFinder finder = new SecondLargestFinder();
        // Gọi method findSecondLargest()
        // Truyền ArrayList vừa nhập vào để xử lý
        int result = finder.findSecondLargest(list);

        // Nếu kết quả là Integer.MIN_VALUE
        // → không tồn tại số lớn thứ hai
        if (result == Integer.MIN_VALUE) {
            System.out.println("No second largest value");
        }
        // Ngược lại, in ra giá trị lớn thứ hai
        else {
            System.out.println("Second largest value is: " + result);
        }


        System.out.println("=================Assignment 03 - Level 01: Calculate the sum of even numbers ==========================");
        // ===============================
        // BƯỚC 1: NHẬP DỮ LIỆU
        // ===============================
        IntInput inputOriginalValue = new IntInput();
        int n = inputOriginalValue.inputInt();

        // ===============================
        // BƯỚC 2: XỬ LÝ LOGIC
        // ===============================
        EvenSumCalculator calculator = new EvenSumCalculator();
        int finalResult = calculator.calculateEvenSum(n);

        // ===============================
        // BƯỚC 3: XUẤT KẾT QUẢ
        // ===============================
        System.out.println("Sum of even numbers from 0 to " + n + " is: " + finalResult);


    }

    }

