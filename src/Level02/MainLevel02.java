package Level02;

public class MainLevel02 {
    public static void main(String[] args) {

        System.out.println("=================Assignment 01 - Level 02: Check the tax fee==========================");
        CheckIncome inputIncome = new CheckIncome();
        double validIncome = inputIncome.checkValidInput();

        // Nếu thu nhập không hợp lệ → dừng chương trình
        if (validIncome == -1) {
            return;
        }

        System.out.printf("Your income in a year is: %,.0f%n", validIncome);
        CheckTaxFee checkTax = new CheckTaxFee();
        double tax = checkTax.taxFee(validIncome);
        System.out.printf("Tax Fee is: %,.0f%n", tax);
        /* Vì sao printf giải quyết được hiển thị các số 3.0E8, 1.05E8?
        %f	số thực
        .0	không lấy phần thập phân
        ,	tách hàng nghìn
        %n	xuống dòng
         */


        System.out.println("=================Assignment 02 - Level 02: Check Palindrome==========================");
        // ===============================
        // BƯỚC 1: NHẬP DỮ LIỆU
        // ===============================
        // Tạo đối tượng nhập chuỗi
        StringInput input = new StringInput();
        // Nhập chuỗi từ bàn phím
        String s = input.inputString();

        // ===============================
        // BƯỚC 2: XỬ LÝ LOGIC
        // ===============================
        // Tạo đối tượng kiểm tra palindrome
        PalindromeChecker checker = new PalindromeChecker();
        // Gọi hàm kiểm tra
        boolean result = checker.isPalindrome(s);

        // ===============================
        // BƯỚC 3: XUẤT KẾT QUẢ
        // ===============================
        // In kết quả ra màn hình
        System.out.println("Is palindrome? " + result);


        System.out.println("=================Assignment 03 - Level 02: Remove the Duplicate Character==========================");
        // ===============================
        // BƯỚC 1: NHẬP DỮ LIỆU
        // ===============================
        InputReader inputValue = new InputReader();
        String stringValue = inputValue.inputString();

        // ===============================
        // BƯỚC 2: XỬ LÝ LOGIC
        // ===============================
        DuplicateCharacterRemover remover = new DuplicateCharacterRemover();
        String resultValue = remover.removeDuplicateChars(stringValue);

        // ===============================
        // BƯỚC 3: XUẤT KẾT QUẢ
        // ===============================
        System.out.println("Result: " + resultValue);


    }

    }

