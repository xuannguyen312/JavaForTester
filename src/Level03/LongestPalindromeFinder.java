package Level03;

public class LongestPalindromeFinder {
    // Method tìm chuỗi palindrome dài nhất
    public String findLongestPalindrome(String s) {

        // ===============================
        // BƯỚC 1: KIỂM TRA ĐẦU VÀO
        // ===============================
        if (s == null || s.length() <= 1) {
            return s; // chuỗi rỗng hoặc độ dài 1 trả về chính nó
        }

        // ===============================
        // BƯỚC 2: KHỞI TẠO BIẾN
        // ===============================
        int start = 0;      // vị trí bắt đầu chuỗi con dài nhất
        int end = 0;        // vị trí kết thúc chuỗi con dài nhất

        // ===============================
        // BƯỚC 3: DUYỆT + CẬP NHẬT
        // ===============================
        for (int i = 0; i < s.length(); i++) {

            // Chuỗi lẻ: mở rộng từ chính i
            int len1 = expandAroundCenter(s, i, i);

            // Chuỗi chẵn: mở rộng từ i và i+1
            int len2 = expandAroundCenter(s, i, i + 1);

            // Lấy độ dài lớn nhất
            int len = Math.max(len1, len2);

            // Cập nhật start và end nếu tìm được chuỗi dài hơn
            if (len > end - start + 1) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }

        // ===============================
        // BƯỚC 4: TRẢ KẾT QUẢ
        // ===============================
        return s.substring(start, end + 1);
    }

    // Method mở rộng chuỗi đối xứng xung quanh trung tâm (left, right)
    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() &&
                Character.toLowerCase(s.charAt(left)) == Character.toLowerCase(s.charAt(right))) {
            left--;
            right++;
        }
        return right - left - 1;
    }

}
