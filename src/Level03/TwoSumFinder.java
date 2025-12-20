package Level03;

import java.util.ArrayList;

public class TwoSumFinder {
    // Method tìm 2 vị trí sao cho tổng bằng target
    // Trả về mảng int gồm 2 index (bắt đầu từ 1)
    public int[] findTwoSum(ArrayList<Integer> numbers, int target) {

        // Kiểm tra dữ liệu đầu vào
        // null → chưa có danh sách
        // size < 2 → không đủ 2 số để cộng
        if (numbers == null || numbers.size() < 2) {
            return new int[0]; // Trả về mảng rỗng
        }

        // Con trỏ trái: bắt đầu từ phần tử đầu tiên
        int left = 0;

        // Con trỏ phải: bắt đầu từ phần tử cuối cùng
        int right = numbers.size() - 1;

        // Vòng lặp chạy khi 2 con trỏ chưa gặp nhau
        while (left < right) {

            // Lấy giá trị tại vị trí left và right rồi cộng lại
            int sum = numbers.get(left) + numbers.get(right);

            // Nếu tổng đúng bằng target
            if (sum == target) {

                // +1 vì đề bài yêu cầu index bắt đầu từ 1 (không phải 0)
                return new int[]{left + 1, right + 1};
            }
            // Nếu tổng nhỏ hơn target
            else if (sum < target) {

                // Mảng tăng dần
                // → muốn tổng lớn hơn thì tăng left
                left++;
            }
            // Nếu tổng lớn hơn target
            else {

                // Muốn tổng nhỏ lại thì giảm right
                right--;
            }
        }

        // Nếu duyệt hết mà không tìm được
        return new int[0];
    }



}
