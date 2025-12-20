package Level03;

import java.util.ArrayList;

public class TwoSumFinderAll {
    // Trả về danh sách các cặp index bắt đầu từ 1
    public ArrayList<int[]> findAllTwoSum(ArrayList<Integer> numbers, int target) {

        ArrayList<int[]> resultList = new ArrayList<>();

        if (numbers == null || numbers.size() < 2) {
            return resultList;
        }

        int left = 0;
        int right = numbers.size() - 1;

        while (left < right) {
            int sum = numbers.get(left) + numbers.get(right);

            if (sum == target) {
                // Lưu cặp vào danh sách
                resultList.add(new int[]{left + 1, right + 1});
                // Di chuyển 2 con trỏ để tìm các cặp khác
                left++;
                right--;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return resultList;
    }
}
