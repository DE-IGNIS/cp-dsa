class Solution {
    public int[] twoSum(int[] nums, int target) {
        int summ = 0;
        int[] answer = { 0, 0 };
        for (int i = 0; i < nums.length- 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                summ = nums[i] + nums[j];
                if (summ == target) {
                    answer[0] = i;
                    answer[1] = j;
                }
            }
        }
        return answer;
    }
}