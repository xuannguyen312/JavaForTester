package Level02;

public class PalindromeChecker {
    // Method kiểm tra chuỗi đối xứng
    public boolean isPalindrome(String s) {

        // ===============================
        // BƯỚC 1: KIỂM TRA ĐẦU VÀO
        // ===============================

        // Nếu chuỗi null → không thể kiểm tra
        if (s == null) {
            return false;
        }

        // Chuẩn hoá chuỗi về chữ thường
        // Ví dụ: "Level" → "level"
        s = s.toLowerCase();

        // Chuỗi rỗng hoặc chỉ có 1 ký tự
        // → luôn là chuỗi đối xứng
        if (s.length() <= 1) {
            return true;
        }

        // ===============================
        // BƯỚC 2: KHỞI TẠO CON TRỎ
        // ===============================

        // Con trỏ trái bắt đầu từ đầu chuỗi
        int left = 0;

        // Con trỏ phải bắt đầu từ cuối chuỗi
        int right = s.length() - 1;

        // ===============================
        // BƯỚC 3: DUYỆT + SO SÁNH
        // ===============================

        // Lặp khi 2 con trỏ chưa gặp nhau
        while (left < right) {

            // Lấy ký tự bên trái
            char leftChar = s.charAt(left);

            // Lấy ký tự bên phải
            char rightChar = s.charAt(right);

            // Nếu 2 ký tự khác nhau
            if (leftChar != rightChar) {

                // Không phải chuỗi đối xứng
                return false;
            }

            // Nếu giống nhau → tiến vào giữa
            left++;
            right--;
        }

        // ===============================
        // BƯỚC 4: KẾT LUẬN
        // ===============================

        // Duyệt hết mà không sai → đối xứng
        return true;
    }
}
