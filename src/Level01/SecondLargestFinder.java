package Level01;
// Import lớp ArrayList để sử dụng danh sách động
import java.util.ArrayList;
// Khai báo class SecondLargestFinder
// Class này chịu trách nhiệm tìm giá trị lớn thứ hai trong danh sách số nguyên
public class SecondLargestFinder {
    // Method tìm giá trị lớn thứ hai
    // Nhận vào một ArrayList<Integer>
    // Trả về số lớn thứ hai hoặc Integer.MIN_VALUE nếu không hợp lệ
    public int findSecondLargest(ArrayList<Integer> list) {

        // Kiểm tra dữ liệu đầu vào:
        // - list == null: danh sách chưa được khởi tạo
        // - list.size() < 2: số phần tử ít hơn 2 → không tồn tại số lớn thứ hai
        if (list == null || list.size() < 2) {
            return Integer.MIN_VALUE;
        }

        // Khởi tạo biến max để lưu giá trị lớn nhất
        // Ban đầu gán bằng giá trị nhỏ nhất có thể của int
        int max = Integer.MIN_VALUE;

        // Khởi tạo biến secondMax để lưu giá trị lớn thứ hai
        // Cũng khởi tạo bằng Integer.MIN_VALUE
        int secondMax = Integer.MIN_VALUE;

        // Duyệt từng phần tử trong ArrayList bằng vòng for-each
        for (int x : list) {
            // Nếu phần tử hiện tại lớn hơn max
            if (x > max) {
                // Đẩy giá trị max cũ xuống secondMax
                secondMax = max;
                // Cập nhật max bằng giá trị mới
                max = x;
            }
            // - x < max: để tránh trùng với max
            // - x > secondMax: lớn hơn giá trị lớn thứ hai hiện tại
            else if (x < max && x > secondMax) {
                // Cập nhật secondMax
                secondMax = x;
            }
        }
        // Trả về giá trị lớn thứ hai
        return secondMax;
    }
}
