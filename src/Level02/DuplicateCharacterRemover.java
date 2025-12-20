package Level02;

import java.util.HashSet;
import java.util.Set;

public class DuplicateCharacterRemover {

    // Method xóa ký tự lặp trong chuỗi
    public String removeDuplicateChars(String s) {

        // ===============================
        // BƯỚC 1: KIỂM TRA ĐẦU VÀO
        // ===============================
        if (s == null || s.isEmpty()) {
            return s; // null hoặc rỗng → trả về luôn
        }

        // ===============================
        // BƯỚC 2: KHỞI TẠO BIẾN
        // ===============================
        Set<Character> seen = new HashSet<>();    // lưu ký tự đã gặp (dùng lowercase để ignore case)
        StringBuilder result = new StringBuilder(); // xây dựng chuỗi kết quả

        // ===============================
        // BƯỚC 3: DUYỆT CHUỖI
        // ===============================
        for (int i = 0; i < s.length(); i++) {

            char currentChar = s.charAt(i);                       // ký tự gốc
            char lowerChar = Character.toLowerCase(currentChar);  // chuyển về lowercase để kiểm tra

            // Nếu chưa gặp ký tự này
            if (!seen.contains(lowerChar)) {
                seen.add(lowerChar);         // đánh dấu đã gặp
                result.append(currentChar);  // giữ nguyên ký tự gốc trong kết quả
            }
            // nếu đã gặp → skip (bỏ qua)
        }

        // ===============================
        // BƯỚC 4: TRẢ KẾT QUẢ
        // ===============================
        return result.toString();
    }

}
