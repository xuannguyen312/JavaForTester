package Level02;

import java.util.Scanner;

public class CheckIncome {
    public double checkValidInput() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Input your income: ");

        String input = sc.nextLine();
        double income;

        try {
            //Thử chuyển chuỗi sang số thực (double)
            // Nếu input là chữ hoặc ký tự đặc biệt, hàm parseDouble sẽ báo lỗi
            // Chương trình sẽ nhảy vào khối catch
            income = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("You inputted an invalid income amount");
            return -1;
            //Kết thúc hàm
            //Báo dữ liệu không hợp lệ
        }

        if (income <= 0) {
            System.out.println("Invalid income (must be greater than 0)");
            return -1;
            //Kết thúc hàm
            //Báo dữ liệu không hợp lệ
        }

        return income;
        /* Thoả hai điều kiện: giá trị nhập vào là số + Giá trị > 0
        => trả về giá trị của biến income
         */
    }
}
