package Level01;

public class EvenSumCalculator {

    // Method tính tổng số chẵn từ 0 đến n
    public int calculateEvenSum(int n) {

        // ===============================
        // BƯỚC 1: KIỂM TRA ĐẦU VÀO
        // ===============================

        // Nếu n < 0 → không hợp lệ
        if (n < 0) {
            return 0;
        }

        // ===============================
        // BƯỚC 2: KHỞI TẠO BIẾN
        // ===============================
        int sum = 0; // biến lưu tổng các số chẵn

        // ===============================
        // BƯỚC 3: DUYỆT + CẬP NHẬT
        // ===============================
        for (int i = 0; i <= n; i += 2) { // i bắt đầu từ 0, nhảy 2 để chỉ lấy số chẵn
            sum += i; // cộng số chẵn vào tổng
        }

        // ===============================
        // BƯỚC 4: TRẢ KẾT QUẢ
        // ===============================
        return sum;
    }

}
